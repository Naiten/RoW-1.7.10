package net.row.helpers;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;
import net.row.RoW;
import net.row.network.PacketSendTrackData;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TrackHelper extends WorldSavedData{
	//Mapping that contains master track id with list of children.
	//Master track is included in this list and is always the first element.
	private List<List<int[]>> masterTrackChildren = new ArrayList<List<int[]>>();
	public static final String filename = "row_mappings";

	public TrackHelper(){
		super(filename);
	}

	public TrackHelper(String mapName){
		this();
	}

	public void addTrack(World world, int[] masterCoords, int[] partCoords){
		//First check to see if track is already registered.
		for(List<int[]> childList : masterTrackChildren){
			for(int[] coords : childList){
				if(Arrays.equals(coords, partCoords)){
					return;
				}
			}
		}

		//Next, check if master track entry is present.
		//If not present add in new entries.
		int masterTrackId = getMasterTrackId(masterCoords);
		if(masterTrackId == -1){
			masterTrackId = masterTrackChildren.size();
			List<int[]> newTrackList = new ArrayList<int[]>();
			newTrackList.add(masterCoords);
			masterTrackChildren.add(masterTrackId, newTrackList);
		}

		//Finally, register track.
		if(!partCoords.equals(masterCoords))
			masterTrackChildren.get(masterTrackId).add(partCoords);
		this.markTrackAdded(world, masterCoords, partCoords);
	}

	public void updateTrack(World world, int[] partCoords){
		int masterTrackId = getMasterTrackId(partCoords);
		if(masterTrackId == -1){
			return;
		}
		List<int[]> trackList = masterTrackChildren.get(masterTrackId);
		for(int[] coords : trackList){
			world.notifyBlockChange(coords[0], coords[1], coords[2], world.getBlock(coords[0], coords[1], coords[2]));
		}
	}

	public void removeTrack(World world, int[] partCoords){
		//First find master track.
		int masterTrackId = getMasterTrackId(partCoords);
		if(masterTrackId == -1){
			return;
		}

		//Next remove all tracks.
		List<int[]> trackList = masterTrackChildren.get(masterTrackId);
		for(int[] coords : trackList){
			world.setBlockToAir(coords[0], coords[1], coords[2]);
			world.removeTileEntity(coords[0], coords[1], coords[2]);
		}

		//Finally, update mappings.
		masterTrackChildren.remove(masterTrackId);
		this.markTrackDeleted(world, partCoords);
	}

	public void sendTracksetToClients(World world){
		this.markDirty();
		if(!world.isRemote){
			for(int i = 0; i < masterTrackChildren.size(); ++i){
				for(int j = 1; j < masterTrackChildren.get(i).size(); ++j){
					RoW.network.sendToAll(new PacketSendTrackData(masterTrackChildren.get(i).get(0), masterTrackChildren.get(i).get(j)));
				}
			}
		}
	}

	private void markTrackAdded(World world, int[] masterCoords, int[] partCoords){
		this.markDirty();
		if(!world.isRemote){
			RoW.network.sendToAll(new PacketSendTrackData(masterCoords, partCoords));
		}
	}

	private void markTrackDeleted(World world, int[] masterCoords){
		this.markDirty();
		if(!world.isRemote){
			RoW.network.sendToAll(new PacketSendTrackData(masterCoords));
		}
	}

	private int getMasterTrackId(int[] childTrackCoords){
		for(int i = 0; i < masterTrackChildren.size(); ++i){
			for(int[] coords : masterTrackChildren.get(i)){
				if(Arrays.equals(childTrackCoords, coords)){
					return i;
				}
			}
		}
		return -1;
	}

	public int[] getMasterTrackPos(int[] partCoords){
		int trackId = getMasterTrackId(partCoords);
		if(trackId != -1){
			return masterTrackChildren.get(trackId).get(0);
		}else{
			return null;
		}
	}

	public List<int[]> getAllTrackPos(){
		List<int[]> allTracks = new ArrayList<int[]>();
		for(List<int[]> trackList : masterTrackChildren){
			allTracks.addAll(trackList);
		}
		return allTracks;
	}

	@Override
	public void readFromNBT(NBTTagCompound tagCompound){
		int numberParts = tagCompound.getInteger("numberParts");
		masterTrackChildren = new ArrayList<List<int[]>>();
		for(int i = 0; i < numberParts; ++i){
			int[] trackData = tagCompound.getIntArray(String.valueOf(i));
			List<int[]> childList = new ArrayList<int[]>();
			for(int j = 0; j < trackData.length/3; ++j){
				int[] trackCoords = new int[]{trackData[3*j], trackData[3*j + 1], trackData[3*j + 2]};
				childList.add(trackCoords);
			}
			masterTrackChildren.add(childList);
		}
	}

	@Override
	public void writeToNBT(NBTTagCompound tagCompound){
		tagCompound.setInteger("numberParts", masterTrackChildren.size());
		for(int i = 0; i < masterTrackChildren.size(); ++i){
			List<int[]> trackList = masterTrackChildren.get(i);
			int[] coordList = new int[3*trackList.size()];
			for(int j = 0; j < trackList.size(); ++j){
				coordList[3*j] = trackList.get(j)[0];
				coordList[3*j + 1] = trackList.get(j)[1];
				coordList[3*j + 2] = trackList.get(j)[2];
			}
			tagCompound.setIntArray(String.valueOf(i), coordList);
		}
	}
}
