package ru.yoomoney.sdk.gui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.view.result.ActivityResultCaller;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.gui.widget.list.ListItemActionView;
import ru.yoomoney.sdk.gui.widget.list.ListItemObjectImageView;
import ru.yoomoney.sdk.gui.widget.list.ListItemView;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0004 !\"#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006$"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/YmBottomSheetDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Landroid/app/Dialog;", "dialog", "Lru/yoomoney/sdk/gui/dialog/YmBottomSheetDialog$DialogContent;", "content", "", "Y", "(Landroid/app/Dialog;Lru/yoomoney/sdk/gui/dialog/YmBottomSheetDialog$DialogContent;)V", "Lru/yoomoney/sdk/gui/dialog/YmBottomSheetDialog$DialogItem;", "item", "Landroid/view/View;", "W", "(Lru/yoomoney/sdk/gui/dialog/YmBottomSheetDialog$DialogItem;)Landroid/view/View;", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/content/DialogInterface;", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lru/yoomoney/sdk/gui/dialog/YmBottomSheetDialog$DialogListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lru/yoomoney/sdk/gui/dialog/YmBottomSheetDialog$DialogListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "c", "Companion", "DialogContent", "DialogItem", "DialogListener", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class YmBottomSheetDialog extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: d */
    private static final String f189715d = YmBottomSheetDialog.class.getSimpleName();

    /* JADX INFO: renamed from: f */
    private static final String f189716f = DialogContent.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private DialogListener listener;

    /* JADX INFO: loaded from: classes12.dex */
    @Parcelize
    @Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/YmBottomSheetDialog$DialogContent;", "Landroid/os/Parcelable;", "", "title", "", "Lru/yoomoney/sdk/gui/dialog/YmBottomSheetDialog$DialogItem;", "items", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "c", "Ljava/util/List;", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class DialogContent implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<DialogContent> CREATOR = new Creator();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private String title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private List items;

        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<DialogContent> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DialogContent createFromParcel(Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                String string = parcel.readString();
                int i3 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(DialogItem.CREATOR.createFromParcel(parcel));
                }
                return new DialogContent(string, arrayList);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DialogContent[] newArray(int i3) {
                return new DialogContent[i3];
            }
        }

        public DialogContent(String str, List items) {
            Intrinsics.m151744j(items, "items");
            this.title = str;
            this.items = items;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final List getItems() {
            return this.items;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final String getTitle() {
            return this.title;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.m151744j(parcel, "out");
            parcel.writeString(this.title);
            List list = this.items;
            parcel.writeInt(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((DialogItem) it.next()).writeToParcel(parcel, flags);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @Parcelize
    @Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0011J \u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u000fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b)\u0010\u000fR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b$\u0010 R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b'\u0010\u000f¨\u0006+"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/YmBottomSheetDialog$DialogItem;", "Landroid/os/Parcelable;", "", "brand", "", "icon", "", "title", "subtitle", "value", C13781a.f101799j, "itemId", "<init>", "(ZLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "c", "()Z", "Ljava/lang/Integer;", "e", "()Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "getTitle", "f", "g", "h", "i", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final /* data */ class DialogItem implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<DialogItem> CREATOR = new Creator();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final boolean brand;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        private final Integer icon;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final String title;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final String subtitle;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        private final String value;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        private final boolean enable;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        private final String itemId;

        /* JADX INFO: loaded from: classes14.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<DialogItem> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DialogItem createFromParcel(Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                return new DialogItem(parcel.readInt() != 0, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DialogItem[] newArray(int i3) {
                return new DialogItem[i3];
            }
        }

        public DialogItem(boolean z2, Integer num, String title, String str, String str2, boolean z3, String itemId) {
            Intrinsics.m151744j(title, "title");
            Intrinsics.m151744j(itemId, "itemId");
            this.brand = z2;
            this.icon = num;
            this.title = title;
            this.subtitle = str;
            this.value = str2;
            this.enable = z3;
            this.itemId = itemId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getBrand() {
            return this.brand;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getEnable() {
            return this.enable;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final Integer getIcon() {
            return this.icon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DialogItem)) {
                return false;
            }
            DialogItem dialogItem = (DialogItem) other;
            return this.brand == dialogItem.brand && Intrinsics.m151739e(this.icon, dialogItem.icon) && Intrinsics.m151739e(this.title, dialogItem.title) && Intrinsics.m151739e(this.subtitle, dialogItem.subtitle) && Intrinsics.m151739e(this.value, dialogItem.value) && this.enable == dialogItem.enable && Intrinsics.m151739e(this.itemId, dialogItem.itemId);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v11, types: [int] */
        /* JADX WARN: Type inference failed for: r0v14 */
        /* JADX WARN: Type inference failed for: r0v15 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        public int hashCode() {
            boolean z2 = this.brand;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int i3 = r2 * 31;
            Integer num = this.icon;
            int iHashCode = (((i3 + (num == null ? 0 : num.hashCode())) * 31) + this.title.hashCode()) * 31;
            String str = this.subtitle;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.value;
            int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
            boolean z3 = this.enable;
            return ((iHashCode3 + (z3 ? 1 : z3)) * 31) + this.itemId.hashCode();
        }

        public String toString() {
            return "DialogItem(brand=" + this.brand + ", icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", value=" + this.value + ", enable=" + this.enable + ", itemId=" + this.itemId + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            int iIntValue;
            Intrinsics.m151744j(parcel, "out");
            parcel.writeInt(this.brand ? 1 : 0);
            Integer num = this.icon;
            if (num == null) {
                iIntValue = 0;
            } else {
                parcel.writeInt(1);
                iIntValue = num.intValue();
            }
            parcel.writeInt(iIntValue);
            parcel.writeString(this.title);
            parcel.writeString(this.subtitle);
            parcel.writeString(this.value);
            parcel.writeInt(this.enable ? 1 : 0);
            parcel.writeString(this.itemId);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/gui/dialog/YmBottomSheetDialog$DialogListener;", "", "", "itemId", "", "a", "(Ljava/lang/String;)V", "handleDialogClose", "()V", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface DialogListener {

        @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class DefaultImpls {
        }

        /* JADX INFO: renamed from: a */
        void m166198a(String itemId);

        void handleDialogClose();
    }

    /* JADX INFO: renamed from: W */
    private final View m166184W(final DialogItem item) {
        ListItemView listItemActionView;
        if (item.getBrand()) {
            Context contextRequireContext = requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext()");
            listItemActionView = new ListItemObjectImageView(contextRequireContext, null, 0, 6, null);
        } else {
            Context contextRequireContext2 = requireContext();
            Intrinsics.m151743i(contextRequireContext2, "requireContext()");
            listItemActionView = new ListItemActionView(contextRequireContext2, null, 0, 6, null);
        }
        listItemActionView.setEnabled(item.getEnable());
        if (item.getIcon() != null) {
            listItemActionView.setLeftIcon(AppCompatResources.m875b(listItemActionView.getContext(), item.getIcon().intValue()));
        }
        listItemActionView.setTitle((CharSequence) item.getTitle());
        listItemActionView.setSubtitle(item.getSubtitle());
        listItemActionView.setValue(item.getValue());
        listItemActionView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.dialog.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YmBottomSheetDialog.m166185X(this.f189738b, item, view);
            }
        });
        return listItemActionView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final void m166185X(YmBottomSheetDialog this$0, DialogItem item, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(item, "$item");
        DialogListener dialogListener = this$0.listener;
        if (dialogListener == null) {
            Intrinsics.m151734B(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            dialogListener = null;
        }
        dialogListener.m166198a(item.getItemId());
        this$0.dismiss();
    }

    /* JADX INFO: renamed from: Y */
    private final void m166186Y(Dialog dialog, DialogContent content) {
        Unit unit;
        TextView textView = (TextView) dialog.findViewById(R.id.f189904j0);
        ViewGroup viewGroup = (ViewGroup) dialog.findViewById(R.id.f189866H);
        String title = content.getTitle();
        if (title != null) {
            Intrinsics.m151743i(textView, "");
            ViewExtensions.m166279i(textView);
            textView.setText(title);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            Intrinsics.m151743i(textView, "");
            ViewExtensions.m166275e(textView);
        }
        Iterator it = content.getItems().iterator();
        while (it.hasNext()) {
            viewGroup.addView(m166184W((DialogItem) it.next()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        DialogListener dialogListener;
        Intrinsics.m151744j(context, "context");
        super.onAttach(context);
        if (context instanceof DialogListener) {
            dialogListener = (DialogListener) context;
        } else {
            if (!(getParentFragment() instanceof DialogListener)) {
                throw new IllegalArgumentException(context + " must implement DialogListener");
            }
            ActivityResultCaller parentFragment = getParentFragment();
            Intrinsics.m151742h(parentFragment, "null cannot be cast to non-null type ru.yoomoney.sdk.gui.dialog.YmBottomSheetDialog.DialogListener");
            dialogListener = (DialogListener) parentFragment;
        }
        this.listener = dialogListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        DialogContent content;
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(requireContext());
        bottomSheetDialog.setContentView(R.layout.f189928a);
        View viewFindViewById = bottomSheetDialog.findViewById(R.id.f189925x);
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(null);
        }
        Bundle arguments = getArguments();
        if (arguments != null && (content = (DialogContent) arguments.getParcelable(f189716f)) != null) {
            Intrinsics.m151743i(content, "content");
            m166186Y(bottomSheetDialog, content);
        }
        return bottomSheetDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        super.onDismiss(dialog);
        DialogListener dialogListener = this.listener;
        if (dialogListener == null) {
            Intrinsics.m151734B(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            dialogListener = null;
        }
        dialogListener.handleDialogClose();
    }
}
