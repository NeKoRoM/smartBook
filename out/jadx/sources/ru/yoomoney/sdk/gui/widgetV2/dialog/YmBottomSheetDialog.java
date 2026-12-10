package ru.yoomoney.sdk.gui.widgetV2.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.result.ActivityResultCaller;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13467f5;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.gui.databinding.YmGuiBottomSheetDialogBinding;
import ru.yoomoney.sdk.gui.widget.ContentScrollView;
import ru.yoomoney.sdk.gui.widget.headline.HeadlineSecondaryView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemDetailView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemImageDetailView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemImageRoundDetailView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemValueDetailView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemValueFadeDetailView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemValuePrimaryDetailView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemVectorDetailView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemVectorFadeDetailView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail.ItemVectorPrimaryDetailView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemDetailLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemImageDetailLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemImageRoundDetailLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemValueDetailLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemValueFadeDetailLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemValuePrimaryDetailLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemVectorDetailLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemVectorFadeDetailLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_detail_large.ItemVectorPrimaryDetailLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemIconView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemImageIconView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemImageRoundIconView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemValueFadeIconView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemValueIconView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemValuePrimaryIconView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemVectorFadeIconView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemVectorIconView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon.ItemVectorPrimaryIconView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon_large.ItemIconLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon_large.ItemImageIconLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon_large.ItemImageRoundIconLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon_large.ItemValueFadeIconLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon_large.ItemValueIconLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon_large.ItemValuePrimaryIconLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon_large.ItemVectorFadeIconLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon_large.ItemVectorIconLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_icon_large.ItemVectorPrimaryIconLargeView;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftImage;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasLeftValue;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasRightIcon;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasSubTitle;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasSubValue;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasTitle;
import ru.yoomoney.sdk.gui.widgetV2.list.item_modifier.HasValue;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 W2\u00020\u0001:\u0006XYZ[\\]B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u0012J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\u0012J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0014J\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u0014J\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001f\u0010\u0012J\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u0014J\u001f\u0010!\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b!\u0010\u0012J\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b\"\u0010\u0014J\u001f\u0010#\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b#\u0010\u0012J\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u0014J\u001d\u0010&\u001a\u00020\u0006*\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'J\u001d\u0010)\u001a\u00020\u0006*\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020+2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010-J!\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J!\u00107\u001a\u00020+2\u0006\u00104\u001a\u00020\u00062\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010;\u001a\u00020+2\u0006\u0010:\u001a\u000209H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020+H\u0016¢\u0006\u0004\b=\u0010\u0003J\u0015\u0010@\u001a\u00020+2\u0006\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010AR\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010LR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010V\u001a\u00020P8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010U¨\u0006^"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBaseBottomSheetDialogFragment;", "<init>", "()V", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$Headline;", "item", "Landroid/view/View;", "a0", "(Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$Headline;)Landroid/view/View;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$MenuItem;", "b0", "(Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$MenuItem;)Landroid/view/View;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$MenuLargeItem;", "d0", "(Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$MenuLargeItem;)Landroid/view/View;", "Landroid/content/Context;", "context", "m0", "(Landroid/content/Context;Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$MenuItem;)Landroid/view/View;", "j0", "(Landroid/content/Context;Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$MenuLargeItem;)Landroid/view/View;", "l0", "k0", "y0", "v0", "x0", "w0", "u0", "t0", "s0", "p0", "r0", "q0", "o0", "n0", "i0", "h0", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "z0", "(Landroid/view/View;Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;)Landroid/view/View;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;", "B0", "(Landroid/view/View;Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;)Landroid/view/View;", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "onDestroyView", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", C13467f5.f100134u, "(Landroidx/fragment/app/FragmentManager;)V", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$DialogListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$DialogListener;", "g0", "()Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$DialogListener;", "A0", "(Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$DialogListener;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "c", "I", "titleDefaultAppearance", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "titleAlertAppearance", "Lru/yoomoney/sdk/gui/gui/databinding/YmGuiBottomSheetDialogBinding;", "f", "Lru/yoomoney/sdk/gui/gui/databinding/YmGuiBottomSheetDialogBinding;", "_binding", "f0", "()Lru/yoomoney/sdk/gui/gui/databinding/YmGuiBottomSheetDialogBinding;", "binding", "g", "Companion", "Content", "ContentItem", "DialogListener", "LeftElement", "RightElement", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class YmBottomSheetDialog extends YmBaseBottomSheetDialogFragment {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: h */
    private static final String f190650h = YmBottomSheetDialog.class.getSimpleName();

    /* JADX INFO: renamed from: i */
    private static final String f190651i = Content.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public DialogListener listener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int titleDefaultAppearance = R.style.f189959c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final int titleAlertAppearance = R.style.f189960d;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private YmGuiBottomSheetDialogBinding _binding;

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\r\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$Companion;", "", "<init>", "()V", "Landroidx/fragment/app/FragmentManager;", "manager", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$Content;", "content", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog;", "a", "(Landroidx/fragment/app/FragmentManager;Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$Content;)Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog;", "", "kotlin.jvm.PlatformType", "CONTENT_TAG", "Ljava/lang/String;", "TAG", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final YmBottomSheetDialog m166590a(FragmentManager manager, Content content) {
            Intrinsics.m151744j(manager, "manager");
            Intrinsics.m151744j(content, "content");
            Fragment fragmentM31016m0 = manager.m31016m0(YmBottomSheetDialog.f190650h);
            YmBottomSheetDialog ymBottomSheetDialog = fragmentM31016m0 instanceof YmBottomSheetDialog ? (YmBottomSheetDialog) fragmentM31016m0 : null;
            if (ymBottomSheetDialog != null) {
                return ymBottomSheetDialog;
            }
            YmBottomSheetDialog ymBottomSheetDialog2 = new YmBottomSheetDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable(YmBottomSheetDialog.f190651i, content);
            ymBottomSheetDialog2.setArguments(bundle);
            return ymBottomSheetDialog2;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Parcelize
    @Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0012\u0010\fJ \u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0006¨\u0006\u001e"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$Content;", "Landroid/os/Parcelable;", "", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem;", "items", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "c", "()Ljava/util/List;", "setItems", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final /* data */ class Content implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Content> CREATOR = new Creator();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private List items;

        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class Creator implements Parcelable.Creator<Content> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Content createFromParcel(Parcel parcel) {
                Intrinsics.m151744j(parcel, "parcel");
                int i3 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList.add(parcel.readParcelable(Content.class.getClassLoader()));
                }
                return new Content(arrayList);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Content[] newArray(int i3) {
                return new Content[i3];
            }
        }

        public Content(List items) {
            Intrinsics.m151744j(items, "items");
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

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Content) && Intrinsics.m151739e(this.items, ((Content) other).items);
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        public String toString() {
            return "Content(items=" + this.items + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            Intrinsics.m151744j(parcel, "out");
            List list = this.items;
            parcel.writeInt(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                parcel.writeParcelable((Parcelable) it.next(), flags);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0003\u0006\u0007\b¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem;", "Landroid/os/Parcelable;", "()V", "Headline", "MenuItem", "MenuLargeItem", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$Headline;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$MenuItem;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$MenuLargeItem;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class ContentItem implements Parcelable {

        /* JADX INFO: loaded from: classes12.dex */
        @Parcelize
        @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\u0006¨\u0006\u001c"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$Headline;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem;", "Landroid/os/Parcelable;", "", "title", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getTitle", "setTitle", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Headline extends ContentItem implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<Headline> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private String title;

            /* JADX INFO: loaded from: classes.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<Headline> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Headline createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new Headline(parcel.readString());
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Headline[] newArray(int i3) {
                    return new Headline[i3];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Headline(String title) {
                super(null);
                Intrinsics.m151744j(title, "title");
                this.title = title;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Headline) && Intrinsics.m151739e(this.title, ((Headline) other).title);
            }

            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                return this.title.hashCode();
            }

            public String toString() {
                return "Headline(title=" + this.title + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                Intrinsics.m151744j(parcel, "out");
                parcel.writeString(this.title);
            }
        }

        @Parcelize
        @Metadata(m150670d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BJ\b\u0007\u0012\u000b\u0010\u0005\u001a\u00070\u0003¢\u0006\u0002\b\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0015J \u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0005\u001a\u00070\u0003¢\u0006\u0002\b\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0012R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b'\u0010/R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b$\u0010/¨\u00061"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$MenuItem;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem;", "Landroid/os/Parcelable;", "", "Lkotlinx/android/parcel/RawValue;", "itemId", "", "title", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "leftElement", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;", "rightElement", "", C13781a.f101799j, "alert", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;ZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "c", "Ljava/lang/String;", "getTitle", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "f", "()Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;", "g", "()Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;", "Z", "()Z", "h", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class MenuItem extends ContentItem implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<MenuItem> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final Object itemId;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            private final String title;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            private final LeftElement leftElement;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            private final RightElement rightElement;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            private final boolean enable;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            private final boolean alert;

            /* JADX INFO: loaded from: classes10.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<MenuItem> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final MenuItem createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new MenuItem(parcel.readValue(MenuItem.class.getClassLoader()), parcel.readString(), (LeftElement) parcel.readParcelable(MenuItem.class.getClassLoader()), (RightElement) parcel.readParcelable(MenuItem.class.getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final MenuItem[] newArray(int i3) {
                    return new MenuItem[i3];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MenuItem(Object itemId, String title, LeftElement leftElement, RightElement rightElement, boolean z2, boolean z3) {
                super(null);
                Intrinsics.m151744j(itemId, "itemId");
                Intrinsics.m151744j(title, "title");
                this.itemId = itemId;
                this.title = title;
                this.leftElement = leftElement;
                this.rightElement = rightElement;
                this.enable = z2;
                this.alert = z3;
            }

            public /* synthetic */ MenuItem(Object obj, String str, LeftElement leftElement, RightElement rightElement, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
                this(obj, str, (i3 & 4) != 0 ? null : leftElement, (i3 & 8) != 0 ? null : rightElement, (i3 & 16) != 0 ? true : z2, (i3 & 32) != 0 ? false : z3);
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getAlert() {
                return this.alert;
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
            public final Object getItemId() {
                return this.itemId;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MenuItem)) {
                    return false;
                }
                MenuItem menuItem = (MenuItem) other;
                return Intrinsics.m151739e(this.itemId, menuItem.itemId) && Intrinsics.m151739e(this.title, menuItem.title) && Intrinsics.m151739e(this.leftElement, menuItem.leftElement) && Intrinsics.m151739e(this.rightElement, menuItem.rightElement) && this.enable == menuItem.enable && this.alert == menuItem.alert;
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final LeftElement getLeftElement() {
                return this.leftElement;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final RightElement getRightElement() {
                return this.rightElement;
            }

            public final String getTitle() {
                return this.title;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v11, types: [int] */
            /* JADX WARN: Type inference failed for: r0v9, types: [int] */
            /* JADX WARN: Type inference failed for: r1v11 */
            /* JADX WARN: Type inference failed for: r1v7, types: [int] */
            /* JADX WARN: Type inference failed for: r1v9 */
            /* JADX WARN: Type inference failed for: r2v2 */
            /* JADX WARN: Type inference failed for: r2v3, types: [int] */
            /* JADX WARN: Type inference failed for: r2v4 */
            public int hashCode() {
                int iHashCode = ((this.itemId.hashCode() * 31) + this.title.hashCode()) * 31;
                LeftElement leftElement = this.leftElement;
                int iHashCode2 = (iHashCode + (leftElement == null ? 0 : leftElement.hashCode())) * 31;
                RightElement rightElement = this.rightElement;
                int iHashCode3 = (iHashCode2 + (rightElement != null ? rightElement.hashCode() : 0)) * 31;
                boolean z2 = this.enable;
                ?? r2 = z2;
                if (z2) {
                    r2 = 1;
                }
                int i3 = (iHashCode3 + r2) * 31;
                boolean z3 = this.alert;
                return i3 + (z3 ? 1 : z3);
            }

            public String toString() {
                return "MenuItem(itemId=" + this.itemId + ", title=" + this.title + ", leftElement=" + this.leftElement + ", rightElement=" + this.rightElement + ", enable=" + this.enable + ", alert=" + this.alert + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                Intrinsics.m151744j(parcel, "out");
                parcel.writeValue(this.itemId);
                parcel.writeString(this.title);
                parcel.writeParcelable(this.leftElement, flags);
                parcel.writeParcelable(this.rightElement, flags);
                parcel.writeInt(this.enable ? 1 : 0);
                parcel.writeInt(this.alert ? 1 : 0);
            }
        }

        /* JADX INFO: loaded from: classes8.dex */
        @Parcelize
        @Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002Bb\b\u0007\u0012\u000b\u0010\u0005\u001a\u00070\u0003¢\u0006\u0002\b\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0017J \u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b \u0010!R\u001c\u0010\u0005\u001a\u00070\u0003¢\u0006\u0002\b\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0014R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b$\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b/\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b*\u00101\u001a\u0004\b&\u00103R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b4\u0010'\u001a\u0004\b)\u0010\u0014¨\u00065"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem$MenuLargeItem;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$ContentItem;", "Landroid/os/Parcelable;", "", "Lkotlinx/android/parcel/RawValue;", "itemId", "", "title", "subTitle", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "leftElement", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;", "rightElement", "", C13781a.f101799j, "alert", "contentDescription", "<init>", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;ZZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "f", "()Ljava/lang/Object;", "c", "Ljava/lang/String;", "getTitle", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "i", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "g", "()Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;", "h", "()Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;", "Z", "e", "()Z", "j", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class MenuLargeItem extends ContentItem implements Parcelable {

            @NotNull
            public static final Parcelable.Creator<MenuLargeItem> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final Object itemId;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            private final String title;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            private final String subTitle;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            private final LeftElement leftElement;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            private final RightElement rightElement;

            /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
            private final boolean enable;

            /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
            private final boolean alert;

            /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
            private final String contentDescription;

            /* JADX INFO: loaded from: classes11.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<MenuLargeItem> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final MenuLargeItem createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new MenuLargeItem(parcel.readValue(MenuLargeItem.class.getClassLoader()), parcel.readString(), parcel.readString(), (LeftElement) parcel.readParcelable(MenuLargeItem.class.getClassLoader()), (RightElement) parcel.readParcelable(MenuLargeItem.class.getClassLoader()), parcel.readInt() != 0, parcel.readInt() != 0, parcel.readString());
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final MenuLargeItem[] newArray(int i3) {
                    return new MenuLargeItem[i3];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MenuLargeItem(Object itemId, String title, String str, LeftElement leftElement, RightElement rightElement, boolean z2, boolean z3, String str2) {
                super(null);
                Intrinsics.m151744j(itemId, "itemId");
                Intrinsics.m151744j(title, "title");
                this.itemId = itemId;
                this.title = title;
                this.subTitle = str;
                this.leftElement = leftElement;
                this.rightElement = rightElement;
                this.enable = z2;
                this.alert = z3;
                this.contentDescription = str2;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final boolean getAlert() {
                return this.alert;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getContentDescription() {
                return this.contentDescription;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final boolean getEnable() {
                return this.enable;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof MenuLargeItem)) {
                    return false;
                }
                MenuLargeItem menuLargeItem = (MenuLargeItem) other;
                return Intrinsics.m151739e(this.itemId, menuLargeItem.itemId) && Intrinsics.m151739e(this.title, menuLargeItem.title) && Intrinsics.m151739e(this.subTitle, menuLargeItem.subTitle) && Intrinsics.m151739e(this.leftElement, menuLargeItem.leftElement) && Intrinsics.m151739e(this.rightElement, menuLargeItem.rightElement) && this.enable == menuLargeItem.enable && this.alert == menuLargeItem.alert && Intrinsics.m151739e(this.contentDescription, menuLargeItem.contentDescription);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final Object getItemId() {
                return this.itemId;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final LeftElement getLeftElement() {
                return this.leftElement;
            }

            public final String getTitle() {
                return this.title;
            }

            /* JADX INFO: renamed from: h, reason: from getter */
            public final RightElement getRightElement() {
                return this.rightElement;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v11, types: [int] */
            /* JADX WARN: Type inference failed for: r1v12, types: [int] */
            /* JADX WARN: Type inference failed for: r1v15 */
            /* JADX WARN: Type inference failed for: r1v19 */
            /* JADX WARN: Type inference failed for: r3v0 */
            /* JADX WARN: Type inference failed for: r3v1, types: [int] */
            /* JADX WARN: Type inference failed for: r3v2 */
            public int hashCode() {
                int iHashCode = ((this.itemId.hashCode() * 31) + this.title.hashCode()) * 31;
                String str = this.subTitle;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                LeftElement leftElement = this.leftElement;
                int iHashCode3 = (iHashCode2 + (leftElement == null ? 0 : leftElement.hashCode())) * 31;
                RightElement rightElement = this.rightElement;
                int iHashCode4 = (iHashCode3 + (rightElement == null ? 0 : rightElement.hashCode())) * 31;
                boolean z2 = this.enable;
                ?? r2 = z2;
                if (z2) {
                    r2 = 1;
                }
                int i3 = (iHashCode4 + r2) * 31;
                boolean z3 = this.alert;
                int i4 = (i3 + (z3 ? 1 : z3)) * 31;
                String str2 = this.contentDescription;
                return i4 + (str2 != null ? str2.hashCode() : 0);
            }

            /* JADX INFO: renamed from: i, reason: from getter */
            public final String getSubTitle() {
                return this.subTitle;
            }

            public String toString() {
                return "MenuLargeItem(itemId=" + this.itemId + ", title=" + this.title + ", subTitle=" + this.subTitle + ", leftElement=" + this.leftElement + ", rightElement=" + this.rightElement + ", enable=" + this.enable + ", alert=" + this.alert + ", contentDescription=" + this.contentDescription + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                Intrinsics.m151744j(parcel, "out");
                parcel.writeValue(this.itemId);
                parcel.writeString(this.title);
                parcel.writeString(this.subTitle);
                parcel.writeParcelable(this.leftElement, flags);
                parcel.writeParcelable(this.rightElement, flags);
                parcel.writeInt(this.enable ? 1 : 0);
                parcel.writeInt(this.alert ? 1 : 0);
                parcel.writeString(this.contentDescription);
            }
        }

        private ContentItem() {
        }

        public /* synthetic */ ContentItem(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001H&¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$DialogListener;", "", "handleDialogClose", "", "itemClick", "itemId", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public interface DialogListener {

        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final class DefaultImpls {
            /* JADX INFO: renamed from: a */
            public static void m166612a(DialogListener dialogListener) {
            }
        }

        void handleDialogClose();

        void itemClick(Object itemId);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\n\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\fB\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\b\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "Landroid/os/Parcelable;", "()V", "HasImage", "HasValue", "Image", "ImageRound", "Value", "ValueFade", "ValuePrimary", "Vector", "VectorFade", "VectorPrimary", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$Image;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$ImageRound;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$Value;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$ValueFade;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$ValuePrimary;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$Vector;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$VectorFade;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$VectorPrimary;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class LeftElement implements Parcelable {

        @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$HasImage;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "iconRes", "c", "()Ljava/lang/Integer;", "badgeRes", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public interface HasImage {
            /* JADX INFO: renamed from: c */
            Integer getBadgeRes();

            /* JADX INFO: renamed from: d */
            int getIconRes();
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$HasValue;", "", "", "getValue", "()Ljava/lang/String;", "value", "", "c", "()Ljava/lang/Integer;", "badgeRes", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public interface HasValue {
            /* JADX INFO: renamed from: c */
            Integer getBadgeRes();

            String getValue();
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Parcelize
        @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$Image;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$HasImage;", "Landroid/os/Parcelable;", "", "iconRes", "badgeRes", "<init>", "(ILjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Image extends LeftElement implements HasImage, Parcelable {

            @NotNull
            public static final Parcelable.Creator<Image> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final int iconRes;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Integer badgeRes;

            /* JADX INFO: loaded from: classes.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<Image> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Image createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new Image(parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Image[] newArray(int i3) {
                    return new Image[i3];
                }
            }

            public Image(int i3, Integer num) {
                super(null);
                this.iconRes = i3;
                this.badgeRes = num;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasImage
            /* JADX INFO: renamed from: c, reason: from getter */
            public Integer getBadgeRes() {
                return this.badgeRes;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasImage
            /* JADX INFO: renamed from: d, reason: from getter */
            public int getIconRes() {
                return this.iconRes;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Image)) {
                    return false;
                }
                Image image = (Image) other;
                return getIconRes() == image.getIconRes() && Intrinsics.m151739e(getBadgeRes(), image.getBadgeRes());
            }

            public int hashCode() {
                return (getIconRes() * 31) + (getBadgeRes() == null ? 0 : getBadgeRes().hashCode());
            }

            public String toString() {
                return "Image(iconRes=" + getIconRes() + ", badgeRes=" + getBadgeRes() + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                int iIntValue;
                Intrinsics.m151744j(parcel, "out");
                parcel.writeInt(this.iconRes);
                Integer num = this.badgeRes;
                if (num == null) {
                    iIntValue = 0;
                } else {
                    parcel.writeInt(1);
                    iIntValue = num.intValue();
                }
                parcel.writeInt(iIntValue);
            }
        }

        /* JADX INFO: loaded from: classes7.dex */
        @Parcelize
        @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$ImageRound;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$HasImage;", "Landroid/os/Parcelable;", "", "iconRes", "badgeRes", "<init>", "(ILjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ImageRound extends LeftElement implements HasImage, Parcelable {

            @NotNull
            public static final Parcelable.Creator<ImageRound> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final int iconRes;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Integer badgeRes;

            /* JADX INFO: loaded from: classes3.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<ImageRound> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ImageRound createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new ImageRound(parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ImageRound[] newArray(int i3) {
                    return new ImageRound[i3];
                }
            }

            public ImageRound(int i3, Integer num) {
                super(null);
                this.iconRes = i3;
                this.badgeRes = num;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasImage
            /* JADX INFO: renamed from: c, reason: from getter */
            public Integer getBadgeRes() {
                return this.badgeRes;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasImage
            /* JADX INFO: renamed from: d, reason: from getter */
            public int getIconRes() {
                return this.iconRes;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ImageRound)) {
                    return false;
                }
                ImageRound imageRound = (ImageRound) other;
                return getIconRes() == imageRound.getIconRes() && Intrinsics.m151739e(getBadgeRes(), imageRound.getBadgeRes());
            }

            public int hashCode() {
                return (getIconRes() * 31) + (getBadgeRes() == null ? 0 : getBadgeRes().hashCode());
            }

            public String toString() {
                return "ImageRound(iconRes=" + getIconRes() + ", badgeRes=" + getBadgeRes() + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                int iIntValue;
                Intrinsics.m151744j(parcel, "out");
                parcel.writeInt(this.iconRes);
                Integer num = this.badgeRes;
                if (num == null) {
                    iIntValue = 0;
                } else {
                    parcel.writeInt(1);
                    iIntValue = num.intValue();
                }
                parcel.writeInt(iIntValue);
            }
        }

        /* JADX INFO: loaded from: classes14.dex */
        @Parcelize
        @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$Value;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$HasValue;", "Landroid/os/Parcelable;", "", "value", "", "badgeRes", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getValue", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Value extends LeftElement implements HasValue, Parcelable {

            @NotNull
            public static final Parcelable.Creator<Value> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String value;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Integer badgeRes;

            /* JADX INFO: loaded from: classes10.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<Value> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Value createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new Value(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Value[] newArray(int i3) {
                    return new Value[i3];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Value(String value, Integer num) {
                super(null);
                Intrinsics.m151744j(value, "value");
                this.value = value;
                this.badgeRes = num;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasValue
            /* JADX INFO: renamed from: c, reason: from getter */
            public Integer getBadgeRes() {
                return this.badgeRes;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Value)) {
                    return false;
                }
                Value value = (Value) other;
                return Intrinsics.m151739e(getValue(), value.getValue()) && Intrinsics.m151739e(getBadgeRes(), value.getBadgeRes());
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasValue
            public String getValue() {
                return this.value;
            }

            public int hashCode() {
                return (getValue().hashCode() * 31) + (getBadgeRes() == null ? 0 : getBadgeRes().hashCode());
            }

            public String toString() {
                return "Value(value=" + getValue() + ", badgeRes=" + getBadgeRes() + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                int iIntValue;
                Intrinsics.m151744j(parcel, "out");
                parcel.writeString(this.value);
                Integer num = this.badgeRes;
                if (num == null) {
                    iIntValue = 0;
                } else {
                    parcel.writeInt(1);
                    iIntValue = num.intValue();
                }
                parcel.writeInt(iIntValue);
            }
        }

        /* JADX INFO: loaded from: classes12.dex */
        @Parcelize
        @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$ValueFade;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$HasValue;", "Landroid/os/Parcelable;", "", "value", "", "badgeRes", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getValue", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ValueFade extends LeftElement implements HasValue, Parcelable {

            @NotNull
            public static final Parcelable.Creator<ValueFade> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String value;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Integer badgeRes;

            /* JADX INFO: loaded from: classes11.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<ValueFade> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ValueFade createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new ValueFade(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ValueFade[] newArray(int i3) {
                    return new ValueFade[i3];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ValueFade(String value, Integer num) {
                super(null);
                Intrinsics.m151744j(value, "value");
                this.value = value;
                this.badgeRes = num;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasValue
            /* JADX INFO: renamed from: c, reason: from getter */
            public Integer getBadgeRes() {
                return this.badgeRes;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ValueFade)) {
                    return false;
                }
                ValueFade valueFade = (ValueFade) other;
                return Intrinsics.m151739e(getValue(), valueFade.getValue()) && Intrinsics.m151739e(getBadgeRes(), valueFade.getBadgeRes());
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasValue
            public String getValue() {
                return this.value;
            }

            public int hashCode() {
                return (getValue().hashCode() * 31) + (getBadgeRes() == null ? 0 : getBadgeRes().hashCode());
            }

            public String toString() {
                return "ValueFade(value=" + getValue() + ", badgeRes=" + getBadgeRes() + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                int iIntValue;
                Intrinsics.m151744j(parcel, "out");
                parcel.writeString(this.value);
                Integer num = this.badgeRes;
                if (num == null) {
                    iIntValue = 0;
                } else {
                    parcel.writeInt(1);
                    iIntValue = num.intValue();
                }
                parcel.writeInt(iIntValue);
            }
        }

        @Parcelize
        @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$ValuePrimary;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$HasValue;", "Landroid/os/Parcelable;", "", "value", "", "badgeRes", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "getValue", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class ValuePrimary extends LeftElement implements HasValue, Parcelable {

            @NotNull
            public static final Parcelable.Creator<ValuePrimary> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final String value;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Integer badgeRes;

            /* JADX INFO: loaded from: classes.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<ValuePrimary> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ValuePrimary createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new ValuePrimary(parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final ValuePrimary[] newArray(int i3) {
                    return new ValuePrimary[i3];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ValuePrimary(String value, Integer num) {
                super(null);
                Intrinsics.m151744j(value, "value");
                this.value = value;
                this.badgeRes = num;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasValue
            /* JADX INFO: renamed from: c, reason: from getter */
            public Integer getBadgeRes() {
                return this.badgeRes;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ValuePrimary)) {
                    return false;
                }
                ValuePrimary valuePrimary = (ValuePrimary) other;
                return Intrinsics.m151739e(getValue(), valuePrimary.getValue()) && Intrinsics.m151739e(getBadgeRes(), valuePrimary.getBadgeRes());
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasValue
            public String getValue() {
                return this.value;
            }

            public int hashCode() {
                return (getValue().hashCode() * 31) + (getBadgeRes() == null ? 0 : getBadgeRes().hashCode());
            }

            public String toString() {
                return "ValuePrimary(value=" + getValue() + ", badgeRes=" + getBadgeRes() + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                int iIntValue;
                Intrinsics.m151744j(parcel, "out");
                parcel.writeString(this.value);
                Integer num = this.badgeRes;
                if (num == null) {
                    iIntValue = 0;
                } else {
                    parcel.writeInt(1);
                    iIntValue = num.intValue();
                }
                parcel.writeInt(iIntValue);
            }
        }

        /* JADX INFO: loaded from: classes9.dex */
        @Parcelize
        @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$Vector;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$HasImage;", "Landroid/os/Parcelable;", "", "iconRes", "badgeRes", "<init>", "(ILjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Vector extends LeftElement implements HasImage, Parcelable {

            @NotNull
            public static final Parcelable.Creator<Vector> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final int iconRes;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Integer badgeRes;

            /* JADX INFO: loaded from: classes10.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<Vector> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Vector createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new Vector(parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Vector[] newArray(int i3) {
                    return new Vector[i3];
                }
            }

            public Vector(int i3, Integer num) {
                super(null);
                this.iconRes = i3;
                this.badgeRes = num;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasImage
            /* JADX INFO: renamed from: c, reason: from getter */
            public Integer getBadgeRes() {
                return this.badgeRes;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasImage
            /* JADX INFO: renamed from: d, reason: from getter */
            public int getIconRes() {
                return this.iconRes;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Vector)) {
                    return false;
                }
                Vector vector = (Vector) other;
                return getIconRes() == vector.getIconRes() && Intrinsics.m151739e(getBadgeRes(), vector.getBadgeRes());
            }

            public int hashCode() {
                return (getIconRes() * 31) + (getBadgeRes() == null ? 0 : getBadgeRes().hashCode());
            }

            public String toString() {
                return "Vector(iconRes=" + getIconRes() + ", badgeRes=" + getBadgeRes() + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                int iIntValue;
                Intrinsics.m151744j(parcel, "out");
                parcel.writeInt(this.iconRes);
                Integer num = this.badgeRes;
                if (num == null) {
                    iIntValue = 0;
                } else {
                    parcel.writeInt(1);
                    iIntValue = num.intValue();
                }
                parcel.writeInt(iIntValue);
            }
        }

        /* JADX INFO: loaded from: classes13.dex */
        @Parcelize
        @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$VectorFade;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$HasImage;", "Landroid/os/Parcelable;", "", "iconRes", "badgeRes", "<init>", "(ILjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class VectorFade extends LeftElement implements HasImage, Parcelable {

            @NotNull
            public static final Parcelable.Creator<VectorFade> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final int iconRes;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Integer badgeRes;

            /* JADX INFO: loaded from: classes11.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<VectorFade> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final VectorFade createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new VectorFade(parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final VectorFade[] newArray(int i3) {
                    return new VectorFade[i3];
                }
            }

            public VectorFade(int i3, Integer num) {
                super(null);
                this.iconRes = i3;
                this.badgeRes = num;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasImage
            /* JADX INFO: renamed from: c, reason: from getter */
            public Integer getBadgeRes() {
                return this.badgeRes;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasImage
            /* JADX INFO: renamed from: d, reason: from getter */
            public int getIconRes() {
                return this.iconRes;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof VectorFade)) {
                    return false;
                }
                VectorFade vectorFade = (VectorFade) other;
                return getIconRes() == vectorFade.getIconRes() && Intrinsics.m151739e(getBadgeRes(), vectorFade.getBadgeRes());
            }

            public int hashCode() {
                return (getIconRes() * 31) + (getBadgeRes() == null ? 0 : getBadgeRes().hashCode());
            }

            public String toString() {
                return "VectorFade(iconRes=" + getIconRes() + ", badgeRes=" + getBadgeRes() + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                int iIntValue;
                Intrinsics.m151744j(parcel, "out");
                parcel.writeInt(this.iconRes);
                Integer num = this.badgeRes;
                if (num == null) {
                    iIntValue = 0;
                } else {
                    parcel.writeInt(1);
                    iIntValue = num.intValue();
                }
                parcel.writeInt(iIntValue);
            }
        }

        /* JADX INFO: loaded from: classes2.dex */
        @Parcelize
        @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001d\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$VectorPrimary;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$LeftElement$HasImage;", "Landroid/os/Parcelable;", "", "iconRes", "badgeRes", "<init>", "(ILjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class VectorPrimary extends LeftElement implements HasImage, Parcelable {

            @NotNull
            public static final Parcelable.Creator<VectorPrimary> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final int iconRes;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Integer badgeRes;

            /* JADX INFO: loaded from: classes.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<VectorPrimary> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final VectorPrimary createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new VectorPrimary(parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final VectorPrimary[] newArray(int i3) {
                    return new VectorPrimary[i3];
                }
            }

            public VectorPrimary(int i3, Integer num) {
                super(null);
                this.iconRes = i3;
                this.badgeRes = num;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasImage
            /* JADX INFO: renamed from: c, reason: from getter */
            public Integer getBadgeRes() {
                return this.badgeRes;
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.LeftElement.HasImage
            /* JADX INFO: renamed from: d, reason: from getter */
            public int getIconRes() {
                return this.iconRes;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof VectorPrimary)) {
                    return false;
                }
                VectorPrimary vectorPrimary = (VectorPrimary) other;
                return getIconRes() == vectorPrimary.getIconRes() && Intrinsics.m151739e(getBadgeRes(), vectorPrimary.getBadgeRes());
            }

            public int hashCode() {
                return (getIconRes() * 31) + (getBadgeRes() == null ? 0 : getBadgeRes().hashCode());
            }

            public String toString() {
                return "VectorPrimary(iconRes=" + getIconRes() + ", badgeRes=" + getBadgeRes() + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                int iIntValue;
                Intrinsics.m151744j(parcel, "out");
                parcel.writeInt(this.iconRes);
                Integer num = this.badgeRes;
                if (num == null) {
                    iIntValue = 0;
                } else {
                    parcel.writeInt(1);
                    iIntValue = num.intValue();
                }
                parcel.writeInt(iIntValue);
            }
        }

        private LeftElement() {
        }

        public /* synthetic */ LeftElement(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;", "Landroid/os/Parcelable;", "()V", "Icon", "Value", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement$Icon;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement$Value;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static abstract class RightElement implements Parcelable {

        /* JADX INFO: loaded from: classes6.dex */
        @Parcelize
        @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement$Icon;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;", "", "iconRes", "tintColor", "<init>", "(ILjava/lang/Integer;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "c", "Ljava/lang/Integer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/Integer;", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Icon extends RightElement {

            @NotNull
            public static final Parcelable.Creator<Icon> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final int iconRes;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            private final Integer tintColor;

            /* JADX INFO: loaded from: classes7.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<Icon> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Icon createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new Icon(parcel.readInt(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Icon[] newArray(int i3) {
                    return new Icon[i3];
                }
            }

            public Icon(int i3, Integer num) {
                super(null);
                this.iconRes = i3;
                this.tintColor = num;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final int getIconRes() {
                return this.iconRes;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final Integer getTintColor() {
                return this.tintColor;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Icon)) {
                    return false;
                }
                Icon icon = (Icon) other;
                return this.iconRes == icon.iconRes && Intrinsics.m151739e(this.tintColor, icon.tintColor);
            }

            public int hashCode() {
                int i3 = this.iconRes * 31;
                Integer num = this.tintColor;
                return i3 + (num == null ? 0 : num.hashCode());
            }

            public String toString() {
                return "Icon(iconRes=" + this.iconRes + ", tintColor=" + this.tintColor + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                int iIntValue;
                Intrinsics.m151744j(parcel, "out");
                parcel.writeInt(this.iconRes);
                Integer num = this.tintColor;
                if (num == null) {
                    iIntValue = 0;
                } else {
                    parcel.writeInt(1);
                    iIntValue = num.intValue();
                }
                parcel.writeInt(iIntValue);
            }
        }

        /* JADX INFO: loaded from: classes10.dex */
        @Parcelize
        @Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ \u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\b¨\u0006\u001c"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement$Value;", "Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBottomSheetDialog$RightElement;", "", "value", "subValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "c", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
        public static final /* data */ class Value extends RightElement {

            @NotNull
            public static final Parcelable.Creator<Value> CREATOR = new Creator();

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final String value;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            private final String subValue;

            /* JADX INFO: loaded from: classes8.dex */
            @Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
            public static final class Creator implements Parcelable.Creator<Value> {
                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Value createFromParcel(Parcel parcel) {
                    Intrinsics.m151744j(parcel, "parcel");
                    return new Value(parcel.readString(), parcel.readString());
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Value[] newArray(int i3) {
                    return new Value[i3];
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Value(String value, String str) {
                super(null);
                Intrinsics.m151744j(value, "value");
                this.value = value;
                this.subValue = str;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getSubValue() {
                return this.subValue;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getValue() {
                return this.value;
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Value)) {
                    return false;
                }
                Value value = (Value) other;
                return Intrinsics.m151739e(this.value, value.value) && Intrinsics.m151739e(this.subValue, value.subValue);
            }

            public int hashCode() {
                int iHashCode = this.value.hashCode() * 31;
                String str = this.subValue;
                return iHashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "Value(value=" + this.value + ", subValue=" + this.subValue + ')';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int flags) {
                Intrinsics.m151744j(parcel, "out");
                parcel.writeString(this.value);
                parcel.writeString(this.subValue);
            }
        }

        private RightElement() {
        }

        public /* synthetic */ RightElement(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: B0 */
    private final View m166559B0(View view, RightElement rightElement) {
        if (rightElement instanceof RightElement.Icon) {
            HasRightIcon hasRightIcon = view instanceof HasRightIcon ? (HasRightIcon) view : null;
            if (hasRightIcon != null) {
                RightElement.Icon icon = (RightElement.Icon) rightElement;
                hasRightIcon.setIcon(AppCompatResources.m875b(view.getContext(), icon.getIconRes()));
                Integer tintColor = icon.getTintColor();
                hasRightIcon.setRightIconTint(ColorStateList.valueOf(tintColor != null ? tintColor.intValue() : ContextCompat.getColor(view.getContext(), R.color.f189820l)));
            }
        } else if (rightElement instanceof RightElement.Value) {
            HasValue hasValue = view instanceof HasValue ? (HasValue) view : null;
            if (hasValue != null) {
                hasValue.setValue(((RightElement.Value) rightElement).getValue());
            }
            HasSubValue hasSubValue = view instanceof HasSubValue ? (HasSubValue) view : null;
            if (hasSubValue != null) {
                hasSubValue.setSubValue(((RightElement.Value) rightElement).getSubValue());
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: a0 */
    private final View m166563a0(ContentItem.Headline item) {
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        HeadlineSecondaryView headlineSecondaryView = new HeadlineSecondaryView(contextRequireContext, null, 0, 6, null);
        headlineSecondaryView.setText(item.getTitle());
        return headlineSecondaryView;
    }

    /* JADX INFO: renamed from: b0 */
    private final View m166564b0(final ContentItem.MenuItem item) {
        View viewM166576o0;
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        LeftElement leftElement = item.getLeftElement();
        if (leftElement instanceof LeftElement.Image) {
            viewM166576o0 = m166574m0(contextRequireContext, item);
        } else if (leftElement instanceof LeftElement.ImageRound) {
            viewM166576o0 = m166573l0(contextRequireContext, item);
        } else if (leftElement instanceof LeftElement.Vector) {
            viewM166576o0 = m166586y0(contextRequireContext, item);
        } else if (leftElement instanceof LeftElement.VectorPrimary) {
            viewM166576o0 = m166585x0(contextRequireContext, item);
        } else if (leftElement instanceof LeftElement.VectorFade) {
            viewM166576o0 = m166582u0(contextRequireContext, item);
        } else if (leftElement instanceof LeftElement.Value) {
            viewM166576o0 = m166580s0(contextRequireContext, item);
        } else if (leftElement instanceof LeftElement.ValuePrimary) {
            viewM166576o0 = m166579r0(contextRequireContext, item);
        } else {
            viewM166576o0 = leftElement instanceof LeftElement.ValueFade ? m166576o0(contextRequireContext, item) : m166570i0(contextRequireContext, item);
        }
        m166559B0(m166587z0(viewM166576o0, item.getLeftElement()), item.getRightElement());
        HasTitle hasTitle = viewM166576o0 instanceof HasTitle ? (HasTitle) viewM166576o0 : null;
        if (hasTitle != null) {
            hasTitle.setTitle(item.getTitle());
            hasTitle.setTitleAppearance(item.getAlert() ? this.titleAlertAppearance : this.titleDefaultAppearance);
        }
        viewM166576o0.setEnabled(item.getEnable());
        viewM166576o0.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widgetV2.dialog.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YmBottomSheetDialog.m166565c0(this.f190697b, item, view);
            }
        });
        return viewM166576o0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final void m166565c0(YmBottomSheetDialog this$0, ContentItem.MenuItem item, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(item, "$item");
        this$0.m166589g0().itemClick(item.getItemId());
        this$0.dismiss();
    }

    /* JADX INFO: renamed from: d0 */
    private final View m166566d0(final ContentItem.MenuLargeItem item) {
        View viewM166575n0;
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext()");
        LeftElement leftElement = item.getLeftElement();
        if (leftElement instanceof LeftElement.Image) {
            viewM166575n0 = m166571j0(contextRequireContext, item);
        } else if (leftElement instanceof LeftElement.ImageRound) {
            viewM166575n0 = m166572k0(contextRequireContext, item);
        } else if (leftElement instanceof LeftElement.Vector) {
            viewM166575n0 = m166583v0(contextRequireContext, item);
        } else if (leftElement instanceof LeftElement.VectorPrimary) {
            viewM166575n0 = m166584w0(contextRequireContext, item);
        } else if (leftElement instanceof LeftElement.VectorFade) {
            viewM166575n0 = m166581t0(contextRequireContext, item);
        } else if (leftElement instanceof LeftElement.Value) {
            viewM166575n0 = m166577p0(contextRequireContext, item);
        } else if (leftElement instanceof LeftElement.ValuePrimary) {
            viewM166575n0 = m166578q0(contextRequireContext, item);
        } else {
            viewM166575n0 = leftElement instanceof LeftElement.ValueFade ? m166575n0(contextRequireContext, item) : m166569h0(contextRequireContext, item);
        }
        m166559B0(m166587z0(viewM166575n0, item.getLeftElement()), item.getRightElement());
        String contentDescription = item.getContentDescription();
        if (contentDescription != null) {
            viewM166575n0.setContentDescription(contentDescription);
        }
        HasTitle hasTitle = viewM166575n0 instanceof HasTitle ? (HasTitle) viewM166575n0 : null;
        if (hasTitle != null) {
            hasTitle.setTitle(item.getTitle());
            hasTitle.setTitleAppearance(item.getAlert() ? this.titleAlertAppearance : this.titleDefaultAppearance);
        }
        HasSubTitle hasSubTitle = viewM166575n0 instanceof HasSubTitle ? (HasSubTitle) viewM166575n0 : null;
        if (hasSubTitle != null) {
            hasSubTitle.setSubTitle(item.getSubTitle());
        }
        viewM166575n0.setEnabled(item.getEnable());
        viewM166575n0.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.gui.widgetV2.dialog.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                YmBottomSheetDialog.m166567e0(this.f190695b, item, view);
            }
        });
        return viewM166575n0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final void m166567e0(YmBottomSheetDialog this$0, ContentItem.MenuLargeItem item, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(item, "$item");
        this$0.m166589g0().itemClick(item.getItemId());
        this$0.dismiss();
    }

    /* JADX INFO: renamed from: f0 */
    private final YmGuiBottomSheetDialogBinding m166568f0() {
        YmGuiBottomSheetDialogBinding ymGuiBottomSheetDialogBinding = this._binding;
        Intrinsics.m151741g(ymGuiBottomSheetDialogBinding);
        return ymGuiBottomSheetDialogBinding;
    }

    /* JADX INFO: renamed from: h0 */
    private final View m166569h0(Context context, ContentItem.MenuLargeItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemDetailLargeView(context, null, 0, 6, null);
        }
        return new ItemIconLargeView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: i0 */
    private final View m166570i0(Context context, ContentItem.MenuItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemDetailView(context, null, 0, 6, null);
        }
        return new ItemIconView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: j0 */
    private final View m166571j0(Context context, ContentItem.MenuLargeItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemImageDetailLargeView(context, null, 0, 6, null);
        }
        return new ItemImageIconLargeView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: k0 */
    private final View m166572k0(Context context, ContentItem.MenuLargeItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemImageRoundDetailLargeView(context, null, 0, 6, null);
        }
        return new ItemImageRoundIconLargeView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: l0 */
    private final View m166573l0(Context context, ContentItem.MenuItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemImageRoundDetailView(context, null, 0, 6, null);
        }
        return new ItemImageRoundIconView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: m0 */
    private final View m166574m0(Context context, ContentItem.MenuItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemImageDetailView(context, null, 0, 6, null);
        }
        return new ItemImageIconView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: n0 */
    private final View m166575n0(Context context, ContentItem.MenuLargeItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemValueFadeDetailLargeView(context, null, 0, 6, null);
        }
        return new ItemValueFadeIconLargeView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: o0 */
    private final View m166576o0(Context context, ContentItem.MenuItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemValueFadeDetailView(context, null, 0, 6, null);
        }
        return new ItemValueFadeIconView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: p0 */
    private final View m166577p0(Context context, ContentItem.MenuLargeItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemValueDetailLargeView(context, null, 0, 6, null);
        }
        return new ItemValueIconLargeView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: q0 */
    private final View m166578q0(Context context, ContentItem.MenuLargeItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemValuePrimaryDetailLargeView(context, null, 0, 6, null);
        }
        return new ItemValuePrimaryIconLargeView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: r0 */
    private final View m166579r0(Context context, ContentItem.MenuItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemValuePrimaryDetailView(context, null, 0, 6, null);
        }
        return new ItemValuePrimaryIconView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: s0 */
    private final View m166580s0(Context context, ContentItem.MenuItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemValueDetailView(context, null, 0, 6, null);
        }
        return new ItemValueIconView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: t0 */
    private final View m166581t0(Context context, ContentItem.MenuLargeItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemVectorFadeDetailLargeView(context, null, 0, 6, null);
        }
        return new ItemVectorFadeIconLargeView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: u0 */
    private final View m166582u0(Context context, ContentItem.MenuItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemVectorFadeDetailView(context, null, 0, 6, null);
        }
        return new ItemVectorFadeIconView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: v0 */
    private final View m166583v0(Context context, ContentItem.MenuLargeItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemVectorDetailLargeView(context, null, 0, 6, null);
        }
        return new ItemVectorIconLargeView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: w0 */
    private final View m166584w0(Context context, ContentItem.MenuLargeItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemVectorPrimaryDetailLargeView(context, null, 0, 6, null);
        }
        return new ItemVectorPrimaryIconLargeView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: x0 */
    private final View m166585x0(Context context, ContentItem.MenuItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemVectorPrimaryDetailView(context, null, 0, 6, null);
        }
        return new ItemVectorPrimaryIconView(context, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: y0 */
    private final View m166586y0(Context context, ContentItem.MenuItem item) {
        RightElement rightElement = item.getRightElement();
        if (!(rightElement instanceof RightElement.Icon) && (rightElement instanceof RightElement.Value)) {
            return new ItemVectorDetailView(context, null, 0, 6, null);
        }
        return new ItemVectorIconView(context, null, 0, 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: z0 */
    private final View m166587z0(View view, LeftElement leftElement) {
        if (leftElement instanceof LeftElement.HasImage) {
            HasLeftImage hasLeftImage = view instanceof HasLeftImage ? (HasLeftImage) view : null;
            if (hasLeftImage != null) {
                LeftElement.HasImage hasImage = (LeftElement.HasImage) leftElement;
                hasLeftImage.setLeftImage(AppCompatResources.m875b(view.getContext(), hasImage.getIconRes()));
                Integer badgeRes = hasImage.getBadgeRes();
                if (badgeRes != null) {
                    hasLeftImage.setBadge(AppCompatResources.m875b(view.getContext(), badgeRes.intValue()));
                }
            }
        } else if (leftElement instanceof LeftElement.HasValue) {
            HasLeftValue hasLeftValue = view instanceof HasLeftValue ? (HasLeftValue) view : null;
            if (hasLeftValue != null) {
                LeftElement.HasValue hasValue = (LeftElement.HasValue) leftElement;
                hasLeftValue.setLeftValue(hasValue.getValue());
                Integer badgeRes2 = hasValue.getBadgeRes();
                if (badgeRes2 != null) {
                    hasLeftValue.setBadge(AppCompatResources.m875b(view.getContext(), badgeRes2.intValue()));
                }
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: A0 */
    public final void m166588A0(DialogListener dialogListener) {
        Intrinsics.m151744j(dialogListener, "<set-?>");
        this.listener = dialogListener;
    }

    /* JADX INFO: renamed from: g0 */
    public final DialogListener m166589g0() {
        DialogListener dialogListener = this.listener;
        if (dialogListener != null) {
            return dialogListener;
        }
        Intrinsics.m151734B(ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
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
            Intrinsics.m151742h(parentFragment, "null cannot be cast to non-null type ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.DialogListener");
            dialogListener = (DialogListener) parentFragment;
        }
        m166588A0(dialogListener);
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container) {
        Intrinsics.m151744j(inflater, "inflater");
        this._binding = YmGuiBottomSheetDialogBinding.m166236c(inflater, container, false);
        ContentScrollView root = m166568f0().getRoot();
        Intrinsics.m151743i(root, "binding.root");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        super.onDismiss(dialog);
        m166589g0().handleDialogClose();
    }

    @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Content content;
        View viewM166566d0;
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        YmBaseBottomSheetDialogFragment.attachListener$default(this, new Function1<String, Unit>() { // from class: ru.yoomoney.sdk.gui.widgetV2.dialog.YmBottomSheetDialog.onViewCreated.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f175455a;
            }

            public final void invoke(String str) {
                BottomSheetDialogExtentionsKt.m166555a(YmBottomSheetDialog.this).m75238V0(view.getMeasuredHeight());
            }
        }, null, 2, null);
        Bundle arguments = getArguments();
        if (arguments == null || (content = (Content) arguments.getParcelable(f190651i)) == null) {
            return;
        }
        for (ContentItem contentItem : content.getItems()) {
            LinearLayout linearLayout = m166568f0().f190250b;
            if (contentItem instanceof ContentItem.Headline) {
                viewM166566d0 = m166563a0((ContentItem.Headline) contentItem);
            } else if (contentItem instanceof ContentItem.MenuItem) {
                viewM166566d0 = m166564b0((ContentItem.MenuItem) contentItem);
            } else {
                if (!(contentItem instanceof ContentItem.MenuLargeItem)) {
                    throw new NoWhenBranchMatchedException();
                }
                viewM166566d0 = m166566d0((ContentItem.MenuLargeItem) contentItem);
            }
            linearLayout.addView(viewM166566d0);
        }
    }

    public final void show(FragmentManager fragmentManager) {
        Dialog dialog;
        Intrinsics.m151744j(fragmentManager, "fragmentManager");
        if (isAdded()) {
            return;
        }
        if (getDialog() == null || !((dialog = getDialog()) == null || dialog.isShowing())) {
            super.showNow(fragmentManager, f190650h);
        }
    }
}
