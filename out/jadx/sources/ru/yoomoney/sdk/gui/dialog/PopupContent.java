package ru.yoomoney.sdk.gui.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Parcelize
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001a\b\u0017\u0018\u00002\u00020\u0001:\u0004&'()BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b \u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0014\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b\"\u0010\u0018R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0014\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010\u0018¨\u0006*"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/PopupContent;", "Landroid/os/Parcelable;", "", "title", "", "image", "actionText", "hideText", "description", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "describeContents", "()I", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "c", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "setImage", "(Ljava/lang/Integer;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "setActionText", "f", "setHideText", "g", "getDescription", "setDescription", "ListContent", "PromoContent", "TitleListContent", "TitleListItem", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class PopupContent implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PopupContent> CREATOR = new Creator();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private String title;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Integer image;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String actionText;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private String hideText;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private String description;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Creator implements Parcelable.Creator<PopupContent> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PopupContent createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new PopupContent(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final PopupContent[] newArray(int i3) {
            return new PopupContent[i3];
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Parcelize
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BU\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0016\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010\u001a¨\u0006."}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/PopupContent$ListContent;", "Lru/yoomoney/sdk/gui/dialog/PopupContent;", "Landroid/os/Parcelable;", "", "title", "", "image", "actionText", "hideText", "", "", "content", "description", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "h", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "i", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "setImage", "(Ljava/lang/Integer;)V", "j", "c", "setActionText", CampaignEx.JSON_KEY_AD_K, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "setHideText", "l", "Ljava/util/List;", "f", "()Ljava/util/List;", "m", "getDescription", "setDescription", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class ListContent extends PopupContent implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<ListContent> CREATOR = new Creator();

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private String title;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private Integer image;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private String actionText;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private String hideText;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private final List content;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private String description;

        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<ListContent> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ListContent createFromParcel(Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                String string = parcel.readString();
                ArrayList arrayList = null;
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                if (parcel.readInt() != 0) {
                    int i3 = parcel.readInt();
                    arrayList = new ArrayList(i3);
                    for (int i4 = 0; i4 != i3; i4++) {
                        arrayList.add(TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel));
                    }
                }
                return new ListContent(string, numValueOf, string2, string3, arrayList, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ListContent[] newArray(int i3) {
                return new ListContent[i3];
            }
        }

        public ListContent(String str, Integer num, String str2, String str3, List list, String str4) {
            super(str, num, str2, str3, str4);
            this.title = str;
            this.image = num;
            this.actionText = str2;
            this.hideText = str3;
            this.content = list;
            this.description = str4;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getActionText() {
            return this.actionText;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getHideText() {
            return this.hideText;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        /* JADX INFO: renamed from: e, reason: from getter */
        public Integer getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final List getContent() {
            return this.content;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        public String getDescription() {
            return this.description;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        public String getTitle() {
            return this.title;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.m151744j(parcel, "out");
            parcel.writeString(this.title);
            Integer num = this.image;
            if (num == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            }
            parcel.writeString(this.actionText);
            parcel.writeString(this.hideText);
            List list = this.content;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    TextUtils.writeToParcel((CharSequence) it.next(), parcel, flags);
                }
            }
            parcel.writeString(this.description);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Parcelize
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010\u0017R$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R$\u0010\t\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0013\u001a\u0004\b%\u0010\u0015\"\u0004\b&\u0010\u0017¨\u0006'"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/PopupContent$PromoContent;", "Lru/yoomoney/sdk/gui/dialog/PopupContent;", "Landroid/os/Parcelable;", "", "title", "", "image", "actionText", "hideText", "description", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "h", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "i", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "setImage", "(Ljava/lang/Integer;)V", "j", "c", "setActionText", CampaignEx.JSON_KEY_AD_K, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "setHideText", "l", "getDescription", "setDescription", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class PromoContent extends PopupContent implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<PromoContent> CREATOR = new Creator();

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private String title;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private Integer image;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private String actionText;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private String hideText;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private String description;

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<PromoContent> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PromoContent createFromParcel(Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                return new PromoContent(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final PromoContent[] newArray(int i3) {
                return new PromoContent[i3];
            }
        }

        public PromoContent(String str, Integer num, String str2, String str3, String str4) {
            super(str, num, str2, str3, str4);
            this.title = str;
            this.image = num;
            this.actionText = str2;
            this.hideText = str3;
            this.description = str4;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getActionText() {
            return this.actionText;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getHideText() {
            return this.hideText;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        /* JADX INFO: renamed from: e, reason: from getter */
        public Integer getImage() {
            return this.image;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        public String getDescription() {
            return this.description;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        public String getTitle() {
            return this.title;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            int iIntValue;
            Intrinsics.m151744j(parcel, "out");
            parcel.writeString(this.title);
            Integer num = this.image;
            if (num == null) {
                iIntValue = 0;
            } else {
                parcel.writeInt(1);
                iIntValue = num.intValue();
            }
            parcel.writeInt(iIntValue);
            parcel.writeString(this.actionText);
            parcel.writeString(this.hideText);
            parcel.writeString(this.description);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Parcelize
    @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002BU\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0016\u001a\u0004\b\"\u0010\u0018\"\u0004\b#\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0016\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R$\u0010\f\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0016\u001a\u0004\b,\u0010\u0018\"\u0004\b-\u0010\u001a¨\u0006."}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/PopupContent$TitleListContent;", "Lru/yoomoney/sdk/gui/dialog/PopupContent;", "Landroid/os/Parcelable;", "", "title", "", "image", "actionText", "hideText", "", "Lru/yoomoney/sdk/gui/dialog/PopupContent$TitleListItem;", "content", "description", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "h", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "i", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", "setImage", "(Ljava/lang/Integer;)V", "j", "c", "setActionText", CampaignEx.JSON_KEY_AD_K, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "setHideText", "l", "Ljava/util/List;", "f", "()Ljava/util/List;", "m", "getDescription", "setDescription", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class TitleListContent extends PopupContent implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<TitleListContent> CREATOR = new Creator();

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private String title;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private Integer image;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private String actionText;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private String hideText;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private final List content;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private String description;

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<TitleListContent> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TitleListContent createFromParcel(Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                String string = parcel.readString();
                ArrayList arrayList = null;
                Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                if (parcel.readInt() != 0) {
                    int i3 = parcel.readInt();
                    arrayList = new ArrayList(i3);
                    for (int i4 = 0; i4 != i3; i4++) {
                        arrayList.add(TitleListItem.CREATOR.createFromParcel(parcel));
                    }
                }
                return new TitleListContent(string, numValueOf, string2, string3, arrayList, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TitleListContent[] newArray(int i3) {
                return new TitleListContent[i3];
            }
        }

        public TitleListContent(String str, Integer num, String str2, String str3, List list, String str4) {
            super(str, num, str2, str3, str4);
            this.title = str;
            this.image = num;
            this.actionText = str2;
            this.hideText = str3;
            this.content = list;
            this.description = str4;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        /* JADX INFO: renamed from: c, reason: from getter */
        public String getActionText() {
            return this.actionText;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        /* JADX INFO: renamed from: d, reason: from getter */
        public String getHideText() {
            return this.hideText;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        /* JADX INFO: renamed from: e, reason: from getter */
        public Integer getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final List getContent() {
            return this.content;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        public String getDescription() {
            return this.description;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent
        public String getTitle() {
            return this.title;
        }

        @Override // ru.yoomoney.sdk.gui.dialog.PopupContent, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.m151744j(parcel, "out");
            parcel.writeString(this.title);
            Integer num = this.image;
            if (num == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(num.intValue());
            }
            parcel.writeString(this.actionText);
            parcel.writeString(this.hideText);
            List list = this.content;
            if (list == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcel.writeInt(list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((TitleListItem) it.next()).writeToParcel(parcel, flags);
                }
            }
            parcel.writeString(this.description);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Parcelize
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ \u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/PopupContent$TitleListItem;", "Landroid/os/Parcelable;", "", "image", "", "title", "subtitle", "<init>", "(ILjava/lang/CharSequence;Ljava/lang/CharSequence;)V", "describeContents", "()I", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "Ljava/lang/CharSequence;", "e", "()Ljava/lang/CharSequence;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class TitleListItem implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<TitleListItem> CREATOR = new Creator();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int image;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final CharSequence title;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final CharSequence subtitle;

        /* JADX INFO: loaded from: classes11.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<TitleListItem> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TitleListItem createFromParcel(Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                int i3 = parcel.readInt();
                Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
                return new TitleListItem(i3, (CharSequence) creator.createFromParcel(parcel), (CharSequence) creator.createFromParcel(parcel));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TitleListItem[] newArray(int i3) {
                return new TitleListItem[i3];
            }
        }

        public TitleListItem(int i3, CharSequence title, CharSequence charSequence) {
            Intrinsics.m151744j(title, "title");
            this.image = i3;
            this.title = title;
            this.subtitle = charSequence;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getImage() {
            return this.image;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final CharSequence getSubtitle() {
            return this.subtitle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final CharSequence getTitle() {
            return this.title;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.m151744j(parcel, "out");
            parcel.writeInt(this.image);
            TextUtils.writeToParcel(this.title, parcel, flags);
            TextUtils.writeToParcel(this.subtitle, parcel, flags);
        }
    }

    public PopupContent(String str, Integer num, String str2, String str3, String str4) {
        this.title = str;
        this.image = num;
        this.actionText = str2;
        this.hideText = str3;
        this.description = str4;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getActionText() {
        return this.actionText;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public String getHideText() {
        return this.hideText;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public Integer getImage() {
        return this.image;
    }

    public String getDescription() {
        return this.description;
    }

    public String getTitle() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        int iIntValue;
        Intrinsics.m151744j(parcel, "out");
        parcel.writeString(this.title);
        Integer num = this.image;
        if (num == null) {
            iIntValue = 0;
        } else {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        }
        parcel.writeInt(iIntValue);
        parcel.writeString(this.actionText);
        parcel.writeString(this.hideText);
        parcel.writeString(this.description);
    }
}
