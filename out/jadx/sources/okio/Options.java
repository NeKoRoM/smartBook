package okio;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001\u0015B\u001f\b\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0011\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000eH\u0096\u0002R\u001e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0006X\u0080\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, m150671d2 = {"Lokio/Options;", "Lkotlin/collections/AbstractList;", "Lokio/ByteString;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "byteStrings", "", "trie", "", "([Lokio/ByteString;[I)V", "getByteStrings$okio", "()[Lokio/ByteString;", "[Lokio/ByteString;", "size", "", "getSize", "()I", "getTrie$okio", "()[I", "get", "index", "Companion", "okio"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class Options extends AbstractList<ByteString> implements RandomAccess {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final ByteString[] byteStrings;

    @NotNull
    private final int[] trie;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JT\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u000fH\u0002J!\u0010\u0014\u001a\u00020\u00152\u0012\u0010\u000e\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0016\"\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0017R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, m150671d2 = {"Lokio/Options$Companion;", "", "()V", "intCount", "", "Lokio/Buffer;", "getIntCount", "(Lokio/Buffer;)J", "buildTrieRecursive", "", "nodeOffset", "node", "byteStringOffset", "", "byteStrings", "", "Lokio/ByteString;", "fromIndex", "toIndex", "indexes", "of", "Lokio/Options;", "", "([Lokio/ByteString;)Lokio/Options;", "okio"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void buildTrieRecursive(long nodeOffset, Buffer node, int byteStringOffset, List<? extends ByteString> byteStrings, int fromIndex, int toIndex, List<Integer> indexes) throws IOException {
            int i3;
            int i4;
            int i5;
            int i6 = byteStringOffset;
            if (fromIndex >= toIndex) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i7 = fromIndex; i7 < toIndex; i7++) {
                if (byteStrings.get(i7).size() < i6) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            ByteString byteString = byteStrings.get(fromIndex);
            ByteString byteString2 = byteStrings.get(toIndex - 1);
            if (i6 == byteString.size()) {
                int iIntValue = indexes.get(fromIndex).intValue();
                int i8 = fromIndex + 1;
                ByteString byteString3 = byteStrings.get(i8);
                i3 = i8;
                i4 = iIntValue;
                byteString = byteString3;
            } else {
                i3 = fromIndex;
                i4 = -1;
            }
            if (byteString.getByte(i6) == byteString2.getByte(i6)) {
                int iMin = Math.min(byteString.size(), byteString2.size());
                int i9 = 0;
                for (int i10 = i6; i10 < iMin && byteString.getByte(i10) == byteString2.getByte(i10); i10++) {
                    i9++;
                }
                long intCount = nodeOffset + getIntCount(node) + ((long) 2) + ((long) i9) + 1;
                node.writeInt(-i9);
                node.writeInt(i4);
                int i11 = i9 + i6;
                while (i6 < i11) {
                    node.writeInt(byteString.getByte(i6) & 255);
                    i6++;
                }
                if (i3 + 1 == toIndex) {
                    if (i11 != byteStrings.get(i3).size()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    node.writeInt(indexes.get(i3).intValue());
                    return;
                } else {
                    Buffer buffer = new Buffer();
                    node.writeInt(((int) (getIntCount(buffer) + intCount)) * (-1));
                    buildTrieRecursive(intCount, buffer, i11, byteStrings, i3, toIndex, indexes);
                    node.writeAll(buffer);
                    return;
                }
            }
            int i12 = 1;
            for (int i13 = i3 + 1; i13 < toIndex; i13++) {
                if (byteStrings.get(i13 - 1).getByte(i6) != byteStrings.get(i13).getByte(i6)) {
                    i12++;
                }
            }
            long intCount2 = nodeOffset + getIntCount(node) + ((long) 2) + ((long) (i12 * 2));
            node.writeInt(i12);
            node.writeInt(i4);
            for (int i14 = i3; i14 < toIndex; i14++) {
                byte b3 = byteStrings.get(i14).getByte(i6);
                if (i14 == i3 || b3 != byteStrings.get(i14 - 1).getByte(i6)) {
                    node.writeInt(b3 & 255);
                }
            }
            Buffer buffer2 = new Buffer();
            while (i3 < toIndex) {
                byte b4 = byteStrings.get(i3).getByte(i6);
                int i15 = i3 + 1;
                int i16 = i15;
                while (true) {
                    if (i16 >= toIndex) {
                        i5 = toIndex;
                        break;
                    } else {
                        if (b4 != byteStrings.get(i16).getByte(i6)) {
                            i5 = i16;
                            break;
                        }
                        i16++;
                    }
                }
                if (i15 == i5 && i6 + 1 == byteStrings.get(i3).size()) {
                    node.writeInt(indexes.get(i3).intValue());
                } else {
                    node.writeInt(((int) (intCount2 + getIntCount(buffer2))) * (-1));
                    buildTrieRecursive(intCount2, buffer2, i6 + 1, byteStrings, i3, i5, indexes);
                }
                buffer2 = buffer2;
                i3 = i5;
            }
            node.writeAll(buffer2);
        }

        static /* synthetic */ void buildTrieRecursive$default(Companion companion, long j3, Buffer buffer, int i3, List list, int i4, int i5, List list2, int i6, Object obj) throws IOException {
            companion.buildTrieRecursive((i6 & 1) != 0 ? 0L : j3, buffer, (i6 & 4) != 0 ? 0 : i3, list, (i6 & 16) != 0 ? 0 : i4, (i6 & 32) != 0 ? list.size() : i5, list2);
        }

        private final long getIntCount(Buffer buffer) {
            return buffer.size() / ((long) 4);
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: of */
        public final Options m161948of(@NotNull ByteString... byteStrings) throws IOException {
            Intrinsics.m151744j(byteStrings, "byteStrings");
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (byteStrings.length == 0) {
                return new Options(new ByteString[0], new int[]{0, -1}, defaultConstructorMarker);
            }
            List listH1 = ArraysKt.m150937H1(byteStrings);
            CollectionsKt.m151058C(listH1);
            int size = listH1.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                arrayList.add(-1);
            }
            int length = byteStrings.length;
            int i4 = 0;
            int i5 = 0;
            while (i4 < length) {
                arrayList.set(CollectionsKt.m151041m(listH1, byteStrings[i4], 0, 0, 6, null), Integer.valueOf(i5));
                i4++;
                i5++;
            }
            if (((ByteString) listH1.get(0)).size() <= 0) {
                throw new IllegalArgumentException("the empty byte string is not a supported option");
            }
            int i6 = 0;
            while (i6 < listH1.size()) {
                ByteString byteString = (ByteString) listH1.get(i6);
                int i7 = i6 + 1;
                int i8 = i7;
                while (i8 < listH1.size()) {
                    ByteString byteString2 = (ByteString) listH1.get(i8);
                    if (!byteString2.startsWith(byteString)) {
                        break;
                    }
                    if (byteString2.size() == byteString.size()) {
                        throw new IllegalArgumentException(("duplicate option: " + byteString2).toString());
                    }
                    if (((Number) arrayList.get(i8)).intValue() > ((Number) arrayList.get(i6)).intValue()) {
                        listH1.remove(i8);
                        arrayList.remove(i8);
                    } else {
                        i8++;
                    }
                }
                i6 = i7;
            }
            Buffer buffer = new Buffer();
            buildTrieRecursive$default(this, 0L, buffer, 0, listH1, 0, 0, arrayList, 53, null);
            int intCount = (int) getIntCount(buffer);
            int[] iArr = new int[intCount];
            for (int i9 = 0; i9 < intCount; i9++) {
                iArr[i9] = buffer.readInt();
            }
            Object[] objArrCopyOf = Arrays.copyOf(byteStrings, byteStrings.length);
            Intrinsics.m151743i(objArrCopyOf, "copyOf(...)");
            return new Options((ByteString[]) objArrCopyOf, iArr, defaultConstructorMarker);
        }
    }

    private Options(ByteString[] byteStringArr, int[] iArr) {
        this.byteStrings = byteStringArr;
        this.trie = iArr;
    }

    public /* synthetic */ Options(ByteString[] byteStringArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(byteStringArr, iArr);
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: of */
    public static final Options m161947of(@NotNull ByteString... byteStringArr) {
        return INSTANCE.m161948of(byteStringArr);
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ByteString) {
            return contains((ByteString) obj);
        }
        return false;
    }

    public /* bridge */ boolean contains(ByteString byteString) {
        return super.contains(byteString);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    @NotNull
    public ByteString get(int index) {
        return this.byteStrings[index];
    }

    @NotNull
    /* JADX INFO: renamed from: getByteStrings$okio, reason: from getter */
    public final ByteString[] getByteStrings() {
        return this.byteStrings;
    }

    @Override // kotlin.collections.AbstractCollection
    /* JADX INFO: renamed from: getSize */
    public int get_size() {
        return this.byteStrings.length;
    }

    @NotNull
    /* JADX INFO: renamed from: getTrie$okio, reason: from getter */
    public final int[] getTrie() {
        return this.trie;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof ByteString) {
            return indexOf((ByteString) obj);
        }
        return -1;
    }

    public /* bridge */ int indexOf(ByteString byteString) {
        return super.indexOf(byteString);
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof ByteString) {
            return lastIndexOf((ByteString) obj);
        }
        return -1;
    }

    public /* bridge */ int lastIndexOf(ByteString byteString) {
        return super.lastIndexOf(byteString);
    }
}
