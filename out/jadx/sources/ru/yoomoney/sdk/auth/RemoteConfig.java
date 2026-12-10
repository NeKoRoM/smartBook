package ru.yoomoney.sdk.auth;

import android.os.Parcel;
import android.os.Parcelable;
import com.json.mediationsdk.metadata.C13781a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@Parcelize
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b<\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BÝ\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0017J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003Jå\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\t\u0010A\u001a\u00020BHÖ\u0001J\u0013\u0010C\u001a\u00020\u00032\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020BHÖ\u0001J\t\u0010G\u001a\u00020\u0005HÖ\u0001J\u0019\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020BHÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0019R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0019R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0019R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0019R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u0019¨\u0006M"}, m150671d2 = {"Lru/yoomoney/sdk/auth/RemoteConfig;", "Landroid/os/Parcelable;", "restorePasswordEnabled", "", "userAgreementTitle", "", "userWithEmailAgreementTitle", "emailCheckboxVisible", "emailCheckboxTitle", "addEmailTitle", "migrationScreenTitle", "migrationScreenSubtitle", "migrationScreenButtonSubtitle", "hardMigrationScreenTitle", "hardMigrationScreenSubtitle", "hardMigrationScreenButtonSubtitle", "oauthNotFoundTitle", "oauthNotFoundText", "oauthNotFoundEnrollmentTitle", "oauthNotFoundLoginTitle", "openSberIdDialogText", "sberIdBoundSuccessText", "sberIdUnboundDialogText", "(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAddEmailTitle", "()Ljava/lang/String;", "getEmailCheckboxTitle", "getEmailCheckboxVisible", "()Z", "getHardMigrationScreenButtonSubtitle", "getHardMigrationScreenSubtitle", "getHardMigrationScreenTitle", "getMigrationScreenButtonSubtitle", "getMigrationScreenSubtitle", "getMigrationScreenTitle", "getOauthNotFoundEnrollmentTitle", "getOauthNotFoundLoginTitle", "getOauthNotFoundText", "getOauthNotFoundTitle", "getOpenSberIdDialogText", "getRestorePasswordEnabled", "getSberIdBoundSuccessText", "getSberIdUnboundDialogText", "getUserAgreementTitle", "getUserWithEmailAgreementTitle", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class RemoteConfig implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<RemoteConfig> CREATOR = new Creator();

    @Nullable
    private final String addEmailTitle;

    @Nullable
    private final String emailCheckboxTitle;
    private final boolean emailCheckboxVisible;

    @Nullable
    private final String hardMigrationScreenButtonSubtitle;

    @Nullable
    private final String hardMigrationScreenSubtitle;

    @Nullable
    private final String hardMigrationScreenTitle;

    @Nullable
    private final String migrationScreenButtonSubtitle;

    @Nullable
    private final String migrationScreenSubtitle;

    @Nullable
    private final String migrationScreenTitle;

    @Nullable
    private final String oauthNotFoundEnrollmentTitle;

    @Nullable
    private final String oauthNotFoundLoginTitle;

    @Nullable
    private final String oauthNotFoundText;

    @Nullable
    private final String oauthNotFoundTitle;

    @Nullable
    private final String openSberIdDialogText;
    private final boolean restorePasswordEnabled;

    @Nullable
    private final String sberIdBoundSuccessText;

    @Nullable
    private final String sberIdUnboundDialogText;

    @NotNull
    private final String userAgreementTitle;

    @NotNull
    private final String userWithEmailAgreementTitle;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<RemoteConfig> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final RemoteConfig createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new RemoteConfig(parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final RemoteConfig[] newArray(int i3) {
            return new RemoteConfig[i3];
        }
    }

    public RemoteConfig(boolean z2, @NotNull String userAgreementTitle, @NotNull String userWithEmailAgreementTitle, boolean z3, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15) {
        Intrinsics.m151744j(userAgreementTitle, "userAgreementTitle");
        Intrinsics.m151744j(userWithEmailAgreementTitle, "userWithEmailAgreementTitle");
        this.restorePasswordEnabled = z2;
        this.userAgreementTitle = userAgreementTitle;
        this.userWithEmailAgreementTitle = userWithEmailAgreementTitle;
        this.emailCheckboxVisible = z3;
        this.emailCheckboxTitle = str;
        this.addEmailTitle = str2;
        this.migrationScreenTitle = str3;
        this.migrationScreenSubtitle = str4;
        this.migrationScreenButtonSubtitle = str5;
        this.hardMigrationScreenTitle = str6;
        this.hardMigrationScreenSubtitle = str7;
        this.hardMigrationScreenButtonSubtitle = str8;
        this.oauthNotFoundTitle = str9;
        this.oauthNotFoundText = str10;
        this.oauthNotFoundEnrollmentTitle = str11;
        this.oauthNotFoundLoginTitle = str12;
        this.openSberIdDialogText = str13;
        this.sberIdBoundSuccessText = str14;
        this.sberIdUnboundDialogText = str15;
    }

    public /* synthetic */ RemoteConfig(boolean z2, String str, String str2, boolean z3, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? true : z2, str, str2, (i3 & 8) != 0 ? true : z3, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? null : str7, (i3 & 512) != 0 ? null : str8, (i3 & 1024) != 0 ? null : str9, (i3 & C13781a.f101803n) != 0 ? null : str10, (i3 & 4096) != 0 ? null : str11, (i3 & Segment.SIZE) != 0 ? null : str12, (i3 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : str13, (32768 & i3) != 0 ? null : str14, (65536 & i3) != 0 ? null : str15, (131072 & i3) != 0 ? null : str16, (i3 & 262144) != 0 ? null : str17);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRestorePasswordEnabled() {
        return this.restorePasswordEnabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getHardMigrationScreenTitle() {
        return this.hardMigrationScreenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getHardMigrationScreenSubtitle() {
        return this.hardMigrationScreenSubtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getHardMigrationScreenButtonSubtitle() {
        return this.hardMigrationScreenButtonSubtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOauthNotFoundTitle() {
        return this.oauthNotFoundTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getOauthNotFoundText() {
        return this.oauthNotFoundText;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getOauthNotFoundEnrollmentTitle() {
        return this.oauthNotFoundEnrollmentTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getOauthNotFoundLoginTitle() {
        return this.oauthNotFoundLoginTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOpenSberIdDialogText() {
        return this.openSberIdDialogText;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getSberIdBoundSuccessText() {
        return this.sberIdBoundSuccessText;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getSberIdUnboundDialogText() {
        return this.sberIdUnboundDialogText;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserAgreementTitle() {
        return this.userAgreementTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUserWithEmailAgreementTitle() {
        return this.userWithEmailAgreementTitle;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getEmailCheckboxVisible() {
        return this.emailCheckboxVisible;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getEmailCheckboxTitle() {
        return this.emailCheckboxTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAddEmailTitle() {
        return this.addEmailTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMigrationScreenTitle() {
        return this.migrationScreenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMigrationScreenSubtitle() {
        return this.migrationScreenSubtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMigrationScreenButtonSubtitle() {
        return this.migrationScreenButtonSubtitle;
    }

    @NotNull
    public final RemoteConfig copy(boolean restorePasswordEnabled, @NotNull String userAgreementTitle, @NotNull String userWithEmailAgreementTitle, boolean emailCheckboxVisible, @Nullable String emailCheckboxTitle, @Nullable String addEmailTitle, @Nullable String migrationScreenTitle, @Nullable String migrationScreenSubtitle, @Nullable String migrationScreenButtonSubtitle, @Nullable String hardMigrationScreenTitle, @Nullable String hardMigrationScreenSubtitle, @Nullable String hardMigrationScreenButtonSubtitle, @Nullable String oauthNotFoundTitle, @Nullable String oauthNotFoundText, @Nullable String oauthNotFoundEnrollmentTitle, @Nullable String oauthNotFoundLoginTitle, @Nullable String openSberIdDialogText, @Nullable String sberIdBoundSuccessText, @Nullable String sberIdUnboundDialogText) {
        Intrinsics.m151744j(userAgreementTitle, "userAgreementTitle");
        Intrinsics.m151744j(userWithEmailAgreementTitle, "userWithEmailAgreementTitle");
        return new RemoteConfig(restorePasswordEnabled, userAgreementTitle, userWithEmailAgreementTitle, emailCheckboxVisible, emailCheckboxTitle, addEmailTitle, migrationScreenTitle, migrationScreenSubtitle, migrationScreenButtonSubtitle, hardMigrationScreenTitle, hardMigrationScreenSubtitle, hardMigrationScreenButtonSubtitle, oauthNotFoundTitle, oauthNotFoundText, oauthNotFoundEnrollmentTitle, oauthNotFoundLoginTitle, openSberIdDialogText, sberIdBoundSuccessText, sberIdUnboundDialogText);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteConfig)) {
            return false;
        }
        RemoteConfig remoteConfig = (RemoteConfig) other;
        return this.restorePasswordEnabled == remoteConfig.restorePasswordEnabled && Intrinsics.m151739e(this.userAgreementTitle, remoteConfig.userAgreementTitle) && Intrinsics.m151739e(this.userWithEmailAgreementTitle, remoteConfig.userWithEmailAgreementTitle) && this.emailCheckboxVisible == remoteConfig.emailCheckboxVisible && Intrinsics.m151739e(this.emailCheckboxTitle, remoteConfig.emailCheckboxTitle) && Intrinsics.m151739e(this.addEmailTitle, remoteConfig.addEmailTitle) && Intrinsics.m151739e(this.migrationScreenTitle, remoteConfig.migrationScreenTitle) && Intrinsics.m151739e(this.migrationScreenSubtitle, remoteConfig.migrationScreenSubtitle) && Intrinsics.m151739e(this.migrationScreenButtonSubtitle, remoteConfig.migrationScreenButtonSubtitle) && Intrinsics.m151739e(this.hardMigrationScreenTitle, remoteConfig.hardMigrationScreenTitle) && Intrinsics.m151739e(this.hardMigrationScreenSubtitle, remoteConfig.hardMigrationScreenSubtitle) && Intrinsics.m151739e(this.hardMigrationScreenButtonSubtitle, remoteConfig.hardMigrationScreenButtonSubtitle) && Intrinsics.m151739e(this.oauthNotFoundTitle, remoteConfig.oauthNotFoundTitle) && Intrinsics.m151739e(this.oauthNotFoundText, remoteConfig.oauthNotFoundText) && Intrinsics.m151739e(this.oauthNotFoundEnrollmentTitle, remoteConfig.oauthNotFoundEnrollmentTitle) && Intrinsics.m151739e(this.oauthNotFoundLoginTitle, remoteConfig.oauthNotFoundLoginTitle) && Intrinsics.m151739e(this.openSberIdDialogText, remoteConfig.openSberIdDialogText) && Intrinsics.m151739e(this.sberIdBoundSuccessText, remoteConfig.sberIdBoundSuccessText) && Intrinsics.m151739e(this.sberIdUnboundDialogText, remoteConfig.sberIdUnboundDialogText);
    }

    @Nullable
    public final String getAddEmailTitle() {
        return this.addEmailTitle;
    }

    @Nullable
    public final String getEmailCheckboxTitle() {
        return this.emailCheckboxTitle;
    }

    public final boolean getEmailCheckboxVisible() {
        return this.emailCheckboxVisible;
    }

    @Nullable
    public final String getHardMigrationScreenButtonSubtitle() {
        return this.hardMigrationScreenButtonSubtitle;
    }

    @Nullable
    public final String getHardMigrationScreenSubtitle() {
        return this.hardMigrationScreenSubtitle;
    }

    @Nullable
    public final String getHardMigrationScreenTitle() {
        return this.hardMigrationScreenTitle;
    }

    @Nullable
    public final String getMigrationScreenButtonSubtitle() {
        return this.migrationScreenButtonSubtitle;
    }

    @Nullable
    public final String getMigrationScreenSubtitle() {
        return this.migrationScreenSubtitle;
    }

    @Nullable
    public final String getMigrationScreenTitle() {
        return this.migrationScreenTitle;
    }

    @Nullable
    public final String getOauthNotFoundEnrollmentTitle() {
        return this.oauthNotFoundEnrollmentTitle;
    }

    @Nullable
    public final String getOauthNotFoundLoginTitle() {
        return this.oauthNotFoundLoginTitle;
    }

    @Nullable
    public final String getOauthNotFoundText() {
        return this.oauthNotFoundText;
    }

    @Nullable
    public final String getOauthNotFoundTitle() {
        return this.oauthNotFoundTitle;
    }

    @Nullable
    public final String getOpenSberIdDialogText() {
        return this.openSberIdDialogText;
    }

    public final boolean getRestorePasswordEnabled() {
        return this.restorePasswordEnabled;
    }

    @Nullable
    public final String getSberIdBoundSuccessText() {
        return this.sberIdBoundSuccessText;
    }

    @Nullable
    public final String getSberIdUnboundDialogText() {
        return this.sberIdUnboundDialogText;
    }

    @NotNull
    public final String getUserAgreementTitle() {
        return this.userAgreementTitle;
    }

    @NotNull
    public final String getUserWithEmailAgreementTitle() {
        return this.userWithEmailAgreementTitle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v59 */
    public int hashCode() {
        boolean z2 = this.restorePasswordEnabled;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int iM166000a = C26109a.m166000a(this.userWithEmailAgreementTitle, C26109a.m166000a(this.userAgreementTitle, r2 * 31, 31), 31);
        boolean z3 = this.emailCheckboxVisible;
        int i3 = (iM166000a + (z3 ? 1 : z3)) * 31;
        String str = this.emailCheckboxTitle;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.addEmailTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.migrationScreenTitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.migrationScreenSubtitle;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.migrationScreenButtonSubtitle;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.hardMigrationScreenTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.hardMigrationScreenSubtitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.hardMigrationScreenButtonSubtitle;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.oauthNotFoundTitle;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.oauthNotFoundText;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.oauthNotFoundEnrollmentTitle;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.oauthNotFoundLoginTitle;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.openSberIdDialogText;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.sberIdBoundSuccessText;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.sberIdUnboundDialogText;
        return iHashCode14 + (str15 != null ? str15.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RemoteConfig(restorePasswordEnabled=" + this.restorePasswordEnabled + ", userAgreementTitle=" + this.userAgreementTitle + ", userWithEmailAgreementTitle=" + this.userWithEmailAgreementTitle + ", emailCheckboxVisible=" + this.emailCheckboxVisible + ", emailCheckboxTitle=" + this.emailCheckboxTitle + ", addEmailTitle=" + this.addEmailTitle + ", migrationScreenTitle=" + this.migrationScreenTitle + ", migrationScreenSubtitle=" + this.migrationScreenSubtitle + ", migrationScreenButtonSubtitle=" + this.migrationScreenButtonSubtitle + ", hardMigrationScreenTitle=" + this.hardMigrationScreenTitle + ", hardMigrationScreenSubtitle=" + this.hardMigrationScreenSubtitle + ", hardMigrationScreenButtonSubtitle=" + this.hardMigrationScreenButtonSubtitle + ", oauthNotFoundTitle=" + this.oauthNotFoundTitle + ", oauthNotFoundText=" + this.oauthNotFoundText + ", oauthNotFoundEnrollmentTitle=" + this.oauthNotFoundEnrollmentTitle + ", oauthNotFoundLoginTitle=" + this.oauthNotFoundLoginTitle + ", openSberIdDialogText=" + this.openSberIdDialogText + ", sberIdBoundSuccessText=" + this.sberIdBoundSuccessText + ", sberIdUnboundDialogText=" + this.sberIdUnboundDialogText + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeInt(this.restorePasswordEnabled ? 1 : 0);
        parcel.writeString(this.userAgreementTitle);
        parcel.writeString(this.userWithEmailAgreementTitle);
        parcel.writeInt(this.emailCheckboxVisible ? 1 : 0);
        parcel.writeString(this.emailCheckboxTitle);
        parcel.writeString(this.addEmailTitle);
        parcel.writeString(this.migrationScreenTitle);
        parcel.writeString(this.migrationScreenSubtitle);
        parcel.writeString(this.migrationScreenButtonSubtitle);
        parcel.writeString(this.hardMigrationScreenTitle);
        parcel.writeString(this.hardMigrationScreenSubtitle);
        parcel.writeString(this.hardMigrationScreenButtonSubtitle);
        parcel.writeString(this.oauthNotFoundTitle);
        parcel.writeString(this.oauthNotFoundText);
        parcel.writeString(this.oauthNotFoundEnrollmentTitle);
        parcel.writeString(this.oauthNotFoundLoginTitle);
        parcel.writeString(this.openSberIdDialogText);
        parcel.writeString(this.sberIdBoundSuccessText);
        parcel.writeString(this.sberIdUnboundDialogText);
    }
}
