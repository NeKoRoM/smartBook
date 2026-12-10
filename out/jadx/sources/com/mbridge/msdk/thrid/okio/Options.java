package com.mbridge.msdk.thrid.okio;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes12.dex */
public final class Options extends AbstractList<ByteString> implements RandomAccess {
    final ByteString[] byteStrings;
    final int[] trie;

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    private static void buildTrieRecursive(long j3, Buffer buffer, int i3, List<ByteString> list, int i4, int i5, List<Integer> list2) {
        int iIntValue;
        int i6;
        int i7;
        int i8;
        if (i4 >= i5) {
            throw new AssertionError();
        }
        for (int i9 = i4; i9 < i5; i9++) {
            if (list.get(i9).size() < i3) {
                throw new AssertionError();
            }
        }
        ByteString byteString = list.get(i4);
        ByteString byteString2 = list.get(i5 - 1);
        if (i3 == byteString.size()) {
            int i10 = i4 + 1;
            i6 = i10;
            iIntValue = list2.get(i4).intValue();
            byteString = list.get(i10);
        } else {
            iIntValue = -1;
            i6 = i4;
        }
        if (byteString.getByte(i3) == byteString2.getByte(i3)) {
            int iMin = Math.min(byteString.size(), byteString2.size());
            int i11 = 0;
            for (int i12 = i3; i12 < iMin && byteString.getByte(i12) == byteString2.getByte(i12); i12++) {
                i11++;
            }
            long jIntCount = 1 + j3 + ((long) intCount(buffer)) + 2 + ((long) i11);
            buffer.writeInt(-i11);
            buffer.writeInt(iIntValue);
            int i13 = i3;
            while (true) {
                i7 = i3 + i11;
                if (i13 >= i7) {
                    break;
                }
                buffer.writeInt(byteString.getByte(i13) & 255);
                i13++;
            }
            if (i6 + 1 == i5) {
                if (i7 != list.get(i6).size()) {
                    throw new AssertionError();
                }
                buffer.writeInt(list2.get(i6).intValue());
                return;
            } else {
                Buffer buffer2 = new Buffer();
                buffer.writeInt((int) ((((long) intCount(buffer2)) + jIntCount) * (-1)));
                buildTrieRecursive(jIntCount, buffer2, i7, list, i6, i5, list2);
                buffer.write(buffer2, buffer2.size());
                return;
            }
        }
        int i14 = 1;
        for (int i15 = i6 + 1; i15 < i5; i15++) {
            if (list.get(i15 - 1).getByte(i3) != list.get(i15).getByte(i3)) {
                i14++;
            }
        }
        long jIntCount2 = j3 + ((long) intCount(buffer)) + 2 + ((long) (i14 * 2));
        buffer.writeInt(i14);
        buffer.writeInt(iIntValue);
        for (int i16 = i6; i16 < i5; i16++) {
            byte b3 = list.get(i16).getByte(i3);
            if (i16 == i6 || b3 != list.get(i16 - 1).getByte(i3)) {
                buffer.writeInt(b3 & 255);
            }
        }
        Buffer buffer3 = new Buffer();
        int i17 = i6;
        while (i17 < i5) {
            byte b4 = list.get(i17).getByte(i3);
            int i18 = i17 + 1;
            int i19 = i18;
            while (true) {
                if (i19 >= i5) {
                    i8 = i5;
                    break;
                } else {
                    if (b4 != list.get(i19).getByte(i3)) {
                        i8 = i19;
                        break;
                    }
                    i19++;
                }
            }
            if (i18 == i8 && i3 + 1 == list.get(i17).size()) {
                buffer.writeInt(list2.get(i17).intValue());
            } else {
                buffer.writeInt((int) ((((long) intCount(buffer3)) + jIntCount2) * (-1)));
                buildTrieRecursive(jIntCount2, buffer3, i3 + 1, list, i17, i8, list2);
            }
            buffer3 = buffer3;
            i17 = i8;
        }
        Buffer buffer4 = buffer3;
        buffer.write(buffer4, buffer4.size());
    }

    private static int intCount(Buffer buffer) {
        return (int) (buffer.size() / 4);
    }

    /* JADX INFO: renamed from: of */
    public static Options m114552of(ByteString... byteStringArr) {
        if (byteStringArr.length == 0) {
            return new Options(new ByteString[0], new int[]{0, -1});
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(byteStringArr));
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(-1);
        }
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            arrayList2.set(Collections.binarySearch(arrayList, byteStringArr[i4]), Integer.valueOf(i4));
        }
        if (((ByteString) arrayList.get(0)).size() == 0) {
            throw new IllegalArgumentException("the empty byte string is not a supported option");
        }
        int i5 = 0;
        while (i5 < arrayList.size()) {
            ByteString byteString = (ByteString) arrayList.get(i5);
            int i6 = i5 + 1;
            int i7 = i6;
            while (i7 < arrayList.size()) {
                ByteString byteString2 = (ByteString) arrayList.get(i7);
                if (!byteString2.startsWith(byteString)) {
                    break;
                }
                if (byteString2.size() == byteString.size()) {
                    throw new IllegalArgumentException("duplicate option: " + byteString2);
                }
                if (((Integer) arrayList2.get(i7)).intValue() > ((Integer) arrayList2.get(i5)).intValue()) {
                    arrayList.remove(i7);
                    arrayList2.remove(i7);
                } else {
                    i7++;
                }
            }
            i5 = i6;
        }
        Buffer buffer = new Buffer();
        buildTrieRecursive(0L, buffer, 0, arrayList, 0, arrayList.size(), arrayList2);
        int iIntCount = intCount(buffer);
        int[] iArr = new int[iIntCount];
        for (int i8 = 0; i8 < iIntCount; i8++) {
            iArr[i8] = buffer.readInt();
        }
        if (buffer.exhausted()) {
            return new Options((ByteString[]) byteStringArr.clone(), iArr);
        }
        throw new AssertionError();
    }

    @Override // java.util.AbstractList, java.util.List
    public ByteString get(int i3) {
        return this.byteStrings[i3];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.byteStrings.length;
    }
}
