package com.kursx.smartbook.parallator;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Parcelize
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001bR\"\u0010\n\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0019\u001a\u0004\b$\u0010\u000e\"\u0004\b%\u0010&R4\u00101\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'8F@FX\u0086\u000e¢\u0006\u0018\n\u0004\b)\u0010*\u0012\u0004\b/\u00100\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R4\u00105\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010'8F@FX\u0086\u000e¢\u0006\u0018\n\u0004\b$\u0010*\u0012\u0004\b4\u00100\u001a\u0004\b2\u0010,\"\u0004\b3\u0010.¨\u00066"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/ChapterItem;", "Landroid/os/Parcelable;", "", "new", "", "name", "source", "translation", "translationFilePath", "sourceFilePath", "deleted", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "i", "()Z", "j", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "l", "(Ljava/lang/String;)V", "e", "o", "g", "r", "c", CampaignEx.JSON_KEY_AD_K, "(Z)V", "Ljava/io/File;", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/io/File;", "f", "()Ljava/io/File;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/io/File;)V", "getSourceFile$annotations", "()V", "sourceFile", "h", "t", "getTranslationFile$annotations", "translationFile", "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChapterItem implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ChapterItem> CREATOR = new Creator();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private transient File sourceFile;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private transient File translationFile;

    @SerializedName("deleted")
    private boolean deleted;

    @SerializedName("name")
    @NotNull
    private String name;

    @SerializedName("new")
    private final boolean new;

    @SerializedName("source")
    @Nullable
    private String source;

    @SerializedName("sourceFilePath")
    @Nullable
    private String sourceFilePath;

    @SerializedName("translation")
    @Nullable
    private String translation;

    @SerializedName("translationFilePath")
    @Nullable
    private String translationFilePath;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ChapterItem> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ChapterItem createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new ChapterItem(parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ChapterItem[] newArray(int i3) {
            return new ChapterItem[i3];
        }
    }

    public ChapterItem(boolean z2, String name, String str, String str2, String str3, String str4, boolean z3) {
        Intrinsics.m151744j(name, "name");
        this.new = z2;
        this.name = name;
        this.source = str;
        this.translation = str2;
        this.translationFilePath = str3;
        this.sourceFilePath = str4;
        this.deleted = z3;
        this.sourceFile = str4 != null ? new File(str4) : null;
        String str5 = this.translationFilePath;
        this.translationFile = str5 != null ? new File(str5) : null;
    }

    public /* synthetic */ ChapterItem(boolean z2, String str, String str2, String str3, String str4, String str5, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? null : str3, (i3 & 16) != 0 ? null : str4, (i3 & 32) != 0 ? null : str5, (i3 & 64) != 0 ? false : z3);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getDeleted() {
        return this.deleted;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getNew() {
        return this.new;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: f */
    public final File m104703f() {
        String str = this.sourceFilePath;
        if (str != null) {
            return new File(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTranslation() {
        return this.translation;
    }

    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: h */
    public final File m104705h() {
        String str = this.translationFilePath;
        if (str != null) {
            return new File(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m104706i() {
        return (this.source == null && m104703f() == null) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m104707j() {
        return (this.translation == null && m104705h() == null) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    public final void m104708k(boolean z2) {
        this.deleted = z2;
    }

    /* JADX INFO: renamed from: l */
    public final void m104709l(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.name = str;
    }

    /* JADX INFO: renamed from: o */
    public final void m104710o(String str) {
        this.source = str;
    }

    /* JADX INFO: renamed from: q */
    public final void m104711q(File file) {
        this.sourceFilePath = file != null ? file.getAbsolutePath() : null;
        this.sourceFile = file;
    }

    /* JADX INFO: renamed from: r */
    public final void m104712r(String str) {
        this.translation = str;
    }

    /* JADX INFO: renamed from: t */
    public final void m104713t(File file) {
        this.translationFilePath = file != null ? file.getAbsolutePath() : null;
        this.translationFile = file;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.m151744j(dest, "dest");
        dest.writeInt(this.new ? 1 : 0);
        dest.writeString(this.name);
        dest.writeString(this.source);
        dest.writeString(this.translation);
        dest.writeString(this.translationFilePath);
        dest.writeString(this.sourceFilePath);
        dest.writeInt(this.deleted ? 1 : 0);
    }
}
