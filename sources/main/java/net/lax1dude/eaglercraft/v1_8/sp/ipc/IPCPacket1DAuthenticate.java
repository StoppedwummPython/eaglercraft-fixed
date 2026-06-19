package net.lax1dude.eaglercraft.v1_8.sp.ipc;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;

public class IPCPacket1DAuthenticate implements IPCPacketBase {
    public static final int ID = 0x1C;

	public int issueID;

	public IPCPacket1DAuthenticate() {
	}

	@Override
	public void deserialize(DataInput bin) throws IOException {
	}

	@Override
	public void serialize(DataOutput bin) throws IOException {
	}

	@Override
	public int id() {
		return ID;
	}

	@Override
	public int size() {
		return 0;
	}
}
