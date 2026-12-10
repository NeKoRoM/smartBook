package spay.sdk.domain.model.response.bnpl;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000a.C0239x3;
import p000a.C0245y;

/* JADX INFO: loaded from: classes13.dex */
@Parcelize
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0019\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u001f"}, m150671d2 = {"Lspay/sdk/domain/model/response/bnpl/ButtonBnpl;", "Landroid/os/Parcelable;", "activeButtonLogo", "", "inactiveButtonLogo", "header", "content", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActiveButtonLogo", "()Ljava/lang/String;", "getContent", "getHeader", "getInactiveButtonLogo", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "SPaySDK_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final /* data */ class ButtonBnpl implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<ButtonBnpl> CREATOR = new Creator();

    @NotNull
    private final String activeButtonLogo;

    @NotNull
    private final String content;

    @NotNull
    private final String header;

    @NotNull
    private final String inactiveButtonLogo;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<ButtonBnpl> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ButtonBnpl createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new ButtonBnpl(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public final ButtonBnpl[] newArray(int i3) {
            return new ButtonBnpl[i3];
        }
    }

    public ButtonBnpl(@NotNull String activeButtonLogo, @NotNull String inactiveButtonLogo, @NotNull String header, @NotNull String content) {
        Intrinsics.m151744j(activeButtonLogo, "activeButtonLogo");
        Intrinsics.m151744j(inactiveButtonLogo, "inactiveButtonLogo");
        Intrinsics.m151744j(header, "header");
        Intrinsics.m151744j(content, "content");
        this.activeButtonLogo = activeButtonLogo;
        this.inactiveButtonLogo = inactiveButtonLogo;
        this.header = header;
        this.content = content;
    }

    public static /* synthetic */ ButtonBnpl copy$default(ButtonBnpl buttonBnpl, String str, String str2, String str3, String str4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = buttonBnpl.activeButtonLogo;
        }
        if ((i3 & 2) != 0) {
            str2 = buttonBnpl.inactiveButtonLogo;
        }
        if ((i3 & 4) != 0) {
            str3 = buttonBnpl.header;
        }
        if ((i3 & 8) != 0) {
            str4 = buttonBnpl.content;
        }
        return buttonBnpl.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActiveButtonLogo() {
        return this.activeButtonLogo;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInactiveButtonLogo() {
        return this.inactiveButtonLogo;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final ButtonBnpl copy(@NotNull String activeButtonLogo, @NotNull String inactiveButtonLogo, @NotNull String header, @NotNull String content) {
        Intrinsics.m151744j(activeButtonLogo, "activeButtonLogo");
        Intrinsics.m151744j(inactiveButtonLogo, "inactiveButtonLogo");
        Intrinsics.m151744j(header, "header");
        Intrinsics.m151744j(content, "content");
        return new ButtonBnpl(activeButtonLogo, inactiveButtonLogo, header, content);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ButtonBnpl)) {
            return false;
        }
        ButtonBnpl buttonBnpl = (ButtonBnpl) other;
        return Intrinsics.m151739e(this.activeButtonLogo, buttonBnpl.activeButtonLogo) && Intrinsics.m151739e(this.inactiveButtonLogo, buttonBnpl.inactiveButtonLogo) && Intrinsics.m151739e(this.header, buttonBnpl.header) && Intrinsics.m151739e(this.content, buttonBnpl.content);
    }

    @NotNull
    public final String getActiveButtonLogo() {
        return this.activeButtonLogo;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getHeader() {
        return this.header;
    }

    @NotNull
    public final String getInactiveButtonLogo() {
        return this.inactiveButtonLogo;
    }

    public int hashCode() {
        return this.content.hashCode() + C0239x3.m152a(this.header, C0239x3.m152a(this.inactiveButtonLogo, this.activeButtonLogo.hashCode() * 31));
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ButtonBnpl(activeButtonLogo=");
        sb.append(this.activeButtonLogo);
        sb.append(", inactiveButtonLogo=");
        sb.append(this.inactiveButtonLogo);
        sb.append(", header=");
        sb.append(this.header);
        sb.append(", content=");
        return C0245y.m153a(sb, this.content, ')');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.activeButtonLogo);
        parcel.writeString(this.inactiveButtonLogo);
        parcel.writeString(this.header);
        parcel.writeString(this.content);
    }
}
