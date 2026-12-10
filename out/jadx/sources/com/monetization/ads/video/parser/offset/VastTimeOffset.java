package com.monetization.ads.video.parser.offset;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m150671d2 = {"Lcom/monetization/ads/video/parser/offset/VastTimeOffset;", "Landroid/os/Parcelable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
public class VastTimeOffset implements Parcelable {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<VastTimeOffset> CREATOR = new C17688a();

    /* JADX INFO: renamed from: b */
    @Nullable
    private final EnumC17689b f127821b;

    /* JADX INFO: renamed from: c */
    private final float f127822c;

    /* JADX INFO: renamed from: com.monetization.ads.video.parser.offset.VastTimeOffset$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C17688a implements Parcelable.Creator<VastTimeOffset> {
        C17688a() {
        }

        @Override // android.os.Parcelable.Creator
        public final VastTimeOffset createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "source");
            Intrinsics.m151744j(parcel, "parcel");
            return new VastTimeOffset(parcel.readInt() == -1 ? null : EnumC17689b.values()[parcel.readInt()], parcel.readFloat());
        }

        @Override // android.os.Parcelable.Creator
        public final VastTimeOffset[] newArray(int i3) {
            return new VastTimeOffset[i3];
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v2 com.monetization.ads.video.parser.offset.VastTimeOffset$b[], still in use, count: 1, list:
      (r6v2 com.monetization.ads.video.parser.offset.VastTimeOffset$b[]) from 0x0029: INVOKE (r6v2 com.monetization.ads.video.parser.offset.VastTimeOffset$b[]) STATIC call: kotlin.enums.EnumEntriesKt.a(java.lang.Enum[]):kotlin.enums.EnumEntries A[MD:(java.lang.Enum[]):kotlin.enums.EnumEntries (m)]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: com.monetization.ads.video.parser.offset.VastTimeOffset$b */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class EnumC17689b {
        f127823b,
        f127824c,
        f127825d;

        static {
            EnumEntriesKt.m151454a(enumC17689bArr);
        }

        private EnumC17689b() {
            super(str, i);
        }

        public static EnumC17689b valueOf(String str) {
            return (EnumC17689b) Enum.valueOf(EnumC17689b.class, str);
        }

        public static EnumC17689b[] values() {
            return (EnumC17689b[]) f127826e.clone();
        }
    }

    public VastTimeOffset(@Nullable EnumC17689b enumC17689b, float f3) {
        this.f127821b = enumC17689b;
        this.f127822c = f3;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final EnumC17689b getF127821b() {
        return this.f127821b;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final float getF127822c() {
        return this.f127822c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int i3) {
        Intrinsics.m151744j(dest, "dest");
        EnumC17689b enumC17689b = this.f127821b;
        dest.writeInt(enumC17689b != null ? enumC17689b.ordinal() : -1);
        dest.writeFloat(this.f127822c);
    }
}
