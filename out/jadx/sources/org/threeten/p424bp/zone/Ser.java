package org.threeten.p424bp.zone;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import org.threeten.p424bp.ZoneOffset;

/* JADX INFO: loaded from: classes5.dex */
final class Ser implements Externalizable {
    static final byte SZR = 1;
    static final byte ZOT = 2;
    static final byte ZOTRULE = 3;
    private static final long serialVersionUID = -8885321777449118786L;
    private Object object;
    private byte type;

    public Ser() {
    }

    Ser(byte b3, Object obj) {
        this.type = b3;
        this.object = obj;
    }

    static Object read(DataInput dataInput) throws IOException, ClassNotFoundException {
        return readInternal(dataInput.readByte(), dataInput);
    }

    static long readEpochSec(DataInput dataInput) throws IOException {
        int i3 = dataInput.readByte() & 255;
        if (i3 == 255) {
            return dataInput.readLong();
        }
        return (((long) (((i3 << 16) + ((dataInput.readByte() & 255) << 8)) + (dataInput.readByte() & 255))) * 900) - 4575744000L;
    }

    private static Object readInternal(byte b3, DataInput dataInput) throws IOException, ClassNotFoundException {
        if (b3 == 1) {
            return StandardZoneRules.readExternal(dataInput);
        }
        if (b3 == 2) {
            return ZoneOffsetTransition.readExternal(dataInput);
        }
        if (b3 == 3) {
            return ZoneOffsetTransitionRule.readExternal(dataInput);
        }
        throw new StreamCorruptedException("Unknown serialized type");
    }

    static ZoneOffset readOffset(DataInput dataInput) throws IOException {
        byte b3 = dataInput.readByte();
        return b3 == 127 ? ZoneOffset.ofTotalSeconds(dataInput.readInt()) : ZoneOffset.ofTotalSeconds(b3 * 900);
    }

    private Object readResolve() {
        return this.object;
    }

    static void write(Object obj, DataOutput dataOutput) throws IOException {
        writeInternal((byte) 1, obj, dataOutput);
    }

    static void writeEpochSec(long j3, DataOutput dataOutput) throws IOException {
        if (j3 < -4575744000L || j3 >= 10413792000L || j3 % 900 != 0) {
            dataOutput.writeByte(255);
            dataOutput.writeLong(j3);
        } else {
            int i3 = (int) ((j3 + 4575744000L) / 900);
            dataOutput.writeByte((i3 >>> 16) & 255);
            dataOutput.writeByte((i3 >>> 8) & 255);
            dataOutput.writeByte(i3 & 255);
        }
    }

    private static void writeInternal(byte b3, Object obj, DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(b3);
        if (b3 == 1) {
            ((StandardZoneRules) obj).writeExternal(dataOutput);
        } else if (b3 == 2) {
            ((ZoneOffsetTransition) obj).writeExternal(dataOutput);
        } else {
            if (b3 != 3) {
                throw new InvalidClassException("Unknown serialized type");
            }
            ((ZoneOffsetTransitionRule) obj).writeExternal(dataOutput);
        }
    }

    static void writeOffset(ZoneOffset zoneOffset, DataOutput dataOutput) throws IOException {
        int totalSeconds = zoneOffset.getTotalSeconds();
        int i3 = totalSeconds % 900 == 0 ? totalSeconds / 900 : 127;
        dataOutput.writeByte(i3);
        if (i3 == 127) {
            dataOutput.writeInt(totalSeconds);
        }
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        byte b3 = objectInput.readByte();
        this.type = b3;
        this.object = readInternal(b3, objectInput);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        writeInternal(this.type, this.object, objectOutput);
    }
}
