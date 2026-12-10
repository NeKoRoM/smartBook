package com.afollestad.materialdialogs;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt;
import com.afollestad.materialdialogs.internal.button.DialogActionButton;
import com.afollestad.materialdialogs.internal.list.DialogAdapter;
import com.afollestad.materialdialogs.internal.main.DialogLayout;
import com.afollestad.materialdialogs.list.DialogListExtKt;
import com.afollestad.materialdialogs.utils.ColorsKt;
import com.afollestad.materialdialogs.utils.DialogsKt;
import com.afollestad.materialdialogs.utils.FontsKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.afollestad.materialdialogs.utils.ViewsKt;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.C13467f5;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0014\u0018\u0000 \t2\u00020\u0001:\u0001rB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ%\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011JB\u0010\u0017\u001a\u00020\u00002\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00122\u001b\b\u0002\u0010\u0016\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b\u0018\u00010\u0013¢\u0006\u0002\b\u0015¢\u0006\u0004\b\u0017\u0010\u0018JC\u0010\u001b\u001a\u00020\u00002\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00122\u001c\b\u0002\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0013j\u0004\u0018\u0001`\u0019¢\u0006\u0004\b\u001b\u0010\u0018JC\u0010\u001c\u001a\u00020\u00002\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00122\u001c\b\u0002\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0013j\u0004\u0018\u0001`\u0019¢\u0006\u0004\b\u001c\u0010\u0018JE\u0010\u001d\u001a\u00020\u00002\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00122\u001c\b\u0002\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0013j\u0004\u0018\u0001`\u0019H\u0007¢\u0006\u0004\b\u001d\u0010\u0018J%\u0010\u001f\u001a\u00020\u00002\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\bH\u0016¢\u0006\u0004\b!\u0010\nJ\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\"H\u0017¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\"H\u0017¢\u0006\u0004\b)\u0010'J\u000f\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\nJ\u0017\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020+H\u0000¢\u0006\u0004\b-\u0010.R#\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u0002000/8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R*\u0010;\u001a\u00020\"2\u0006\u00106\u001a\u00020\"8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b1\u00109\"\u0004\b:\u0010'R.\u0010C\u001a\u0004\u0018\u00010<2\b\u00106\u001a\u0004\u0018\u00010<8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR.\u0010F\u001a\u0004\u0018\u00010<2\b\u00106\u001a\u0004\u0018\u00010<8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010>\u001a\u0004\b7\u0010@\"\u0004\bE\u0010BR.\u0010J\u001a\u0004\u0018\u00010<2\b\u00106\u001a\u0004\u0018\u00010<8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010>\u001a\u0004\bH\u0010@\"\u0004\bI\u0010BR*\u0010(\u001a\u00020\"2\u0006\u00106\u001a\u00020\"8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u00108\u001a\u0004\bL\u00109\"\u0004\bM\u0010'R*\u0010#\u001a\u00020\"2\u0006\u00106\u001a\u00020\"8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u00108\u001a\u0004\bO\u00109\"\u0004\bP\u0010'R.\u0010X\u001a\u0004\u0018\u00010Q2\b\u00106\u001a\u0004\u0018\u00010Q8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0018\u0010Z\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010YR\u0017\u0010^\u001a\u00020[8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\\\u001a\u0004\bN\u0010]R0\u0010c\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0013j\u0002`\u00190_8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bG\u0010bR0\u0010d\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0013j\u0002`\u00190_8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0017\u0010a\u001a\u0004\bK\u0010bR0\u0010f\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0013j\u0002`\u00190_8\u0000X\u0080\u0004¢\u0006\f\n\u0004\be\u0010a\u001a\u0004\bD\u0010bR0\u0010g\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0013j\u0002`\u00190_8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010a\u001a\u0004\b=\u0010bR*\u0010i\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0013j\u0002`\u00190_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010aR*\u0010j\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0013j\u0002`\u00190_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010aR*\u0010l\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0013j\u0002`\u00190_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010m\u001a\u0004\bR\u0010nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010o\u001a\u0004\bp\u0010q¨\u0006s"}, m150671d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "Landroid/app/Dialog;", "Landroid/content/Context;", "windowContext", "Lcom/afollestad/materialdialogs/DialogBehavior;", "dialogBehavior", "<init>", "(Landroid/content/Context;Lcom/afollestad/materialdialogs/DialogBehavior;)V", "", "w", "()V", CampaignEx.JSON_KEY_AD_K, "", "res", "", "text", "x", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/afollestad/materialdialogs/MaterialDialog;", "", "Lkotlin/Function1;", "Lcom/afollestad/materialdialogs/message/DialogMessageSettings;", "Lkotlin/ExtensionFunctionType;", "applySettings", C13832nb.f102296q, "(Ljava/lang/Integer;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Lcom/afollestad/materialdialogs/MaterialDialog;", "Lcom/afollestad/materialdialogs/DialogCallback;", "click", "u", TtmlNode.TAG_P, "r", "literal", "l", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/afollestad/materialdialogs/MaterialDialog;", C13467f5.f100134u, "", "cancelable", "a", "(Z)Lcom/afollestad/materialdialogs/MaterialDialog;", "setCancelable", "(Z)V", "cancelOnTouchOutside", "setCanceledOnTouchOutside", "dismiss", "Lcom/afollestad/materialdialogs/WhichButton;", "which", "t", "(Lcom/afollestad/materialdialogs/WhichButton;)V", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "e", "()Ljava/util/Map;", "config", "<set-?>", "c", "Z", "()Z", "setAutoDismissEnabled$core", "autoDismissEnabled", "Landroid/graphics/Typeface;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/graphics/Typeface;", "getTitleFont", "()Landroid/graphics/Typeface;", "setTitleFont$core", "(Landroid/graphics/Typeface;)V", "titleFont", "f", "setBodyFont$core", "bodyFont", "g", "getButtonFont", "setButtonFont$core", "buttonFont", "h", "getCancelOnTouchOutside", "setCancelOnTouchOutside$core", "i", "getCancelable", "setCancelable$core", "", "j", "Ljava/lang/Float;", "getCornerRadius", "()Ljava/lang/Float;", "setCornerRadius$core", "(Ljava/lang/Float;)V", "cornerRadius", "Ljava/lang/Integer;", "maxWidth", "Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", "Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", "()Lcom/afollestad/materialdialogs/internal/main/DialogLayout;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "", "m", "Ljava/util/List;", "()Ljava/util/List;", "preShowListeners", "showListeners", "o", "dismissListeners", "cancelListeners", CampaignEx.JSON_KEY_AD_Q, "positiveListeners", "negativeListeners", "s", "neutralListeners", "Landroid/content/Context;", "()Landroid/content/Context;", "Lcom/afollestad/materialdialogs/DialogBehavior;", "getDialogBehavior", "()Lcom/afollestad/materialdialogs/DialogBehavior;", "Companion", "core"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class MaterialDialog extends Dialog {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Map config;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean autoDismissEnabled;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private Typeface titleFont;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Typeface bodyFont;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private Typeface buttonFont;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean cancelOnTouchOutside;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean cancelable;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Float cornerRadius;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private Integer maxWidth;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final DialogLayout view;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final List preShowListeners;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final List showListeners;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final List dismissListeners;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final List cancelListeners;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final List positiveListeners;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final List negativeListeners;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final List neutralListeners;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Context windowContext;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final DialogBehavior dialogBehavior;

    /* JADX INFO: renamed from: v */
    private static DialogBehavior f50520v = ModalDialog.f50544a;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150669bv = {1, 0, 3}, m150672k = 3, m150673mv = {1, 1, 16})
    public final /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f50541a;

        static {
            int[] iArr = new int[WhichButton.values().length];
            f50541a = iArr;
            iArr[WhichButton.POSITIVE.ordinal()] = 1;
            iArr[WhichButton.NEGATIVE.ordinal()] = 2;
            iArr[WhichButton.NEUTRAL.ordinal()] = 3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialDialog(Context windowContext, DialogBehavior dialogBehavior) {
        super(windowContext, ThemeKt.m43425a(windowContext, dialogBehavior));
        Intrinsics.m151745k(windowContext, "windowContext");
        Intrinsics.m151745k(dialogBehavior, "dialogBehavior");
        this.windowContext = windowContext;
        this.dialogBehavior = dialogBehavior;
        this.config = new LinkedHashMap();
        this.autoDismissEnabled = true;
        this.cancelOnTouchOutside = true;
        this.cancelable = true;
        this.preShowListeners = new ArrayList();
        this.showListeners = new ArrayList();
        this.dismissListeners = new ArrayList();
        this.cancelListeners = new ArrayList();
        this.positiveListeners = new ArrayList();
        this.negativeListeners = new ArrayList();
        this.neutralListeners = new ArrayList();
        LayoutInflater layoutInflater = LayoutInflater.from(windowContext);
        Window window = getWindow();
        if (window == null) {
            Intrinsics.m151756v();
        }
        Intrinsics.m151740f(window, "window!!");
        Intrinsics.m151740f(layoutInflater, "layoutInflater");
        ViewGroup viewGroupMo43395e = dialogBehavior.mo43395e(windowContext, window, layoutInflater, this);
        setContentView(viewGroupMo43395e);
        DialogLayout dialogLayoutMo43392b = dialogBehavior.mo43392b(viewGroupMo43395e);
        dialogLayoutMo43392b.m43497a(this);
        this.view = dialogLayoutMo43392b;
        this.titleFont = FontsKt.m43531b(this, null, Integer.valueOf(R.attr.f50563q), 1, null);
        this.bodyFont = FontsKt.m43531b(this, null, Integer.valueOf(R.attr.f50561o), 1, null);
        this.buttonFont = FontsKt.m43531b(this, null, Integer.valueOf(R.attr.f50562p), 1, null);
        m43398k();
    }

    public /* synthetic */ MaterialDialog(Context context, DialogBehavior dialogBehavior, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? f50520v : dialogBehavior);
    }

    /* JADX INFO: renamed from: k */
    private final void m43398k() {
        int iM43521c = ColorsKt.m43521c(this, null, Integer.valueOf(R.attr.f50551e), new Function0<Integer>() { // from class: com.afollestad.materialdialogs.MaterialDialog$invalidateBackgroundColorAndRadius$backgroundColor$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: b */
            public final int m43424b() {
                return ColorsKt.m43521c(this.f50543g, null, Integer.valueOf(R.attr.f50547a), null, 5, null);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                return Integer.valueOf(m43424b());
            }
        }, 1, null);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        DialogBehavior dialogBehavior = this.dialogBehavior;
        DialogLayout dialogLayout = this.view;
        Float f3 = this.cornerRadius;
        dialogBehavior.mo43396f(dialogLayout, iM43521c, f3 != null ? f3.floatValue() : MDUtil.f50860a.m43550n(this.windowContext, R.attr.f50559m, new Function0<Float>() { // from class: com.afollestad.materialdialogs.MaterialDialog$invalidateBackgroundColorAndRadius$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: b */
            public final float m43423b() {
                Context context = this.f50542g.getContext();
                Intrinsics.m151740f(context, "context");
                return context.getResources().getDimension(R.dimen.f50575g);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                return Float.valueOf(m43423b());
            }
        }));
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ MaterialDialog m43399m(MaterialDialog materialDialog, Integer num, Integer num2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = null;
        }
        if ((i3 & 2) != 0) {
            num2 = null;
        }
        return materialDialog.m43416l(num, num2);
    }

    /* JADX INFO: renamed from: o */
    public static /* synthetic */ MaterialDialog m43400o(MaterialDialog materialDialog, Integer num, CharSequence charSequence, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = null;
        }
        if ((i3 & 2) != 0) {
            charSequence = null;
        }
        if ((i3 & 4) != 0) {
            function1 = null;
        }
        return materialDialog.m43417n(num, charSequence, function1);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ MaterialDialog m43401q(MaterialDialog materialDialog, Integer num, CharSequence charSequence, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = null;
        }
        if ((i3 & 2) != 0) {
            charSequence = null;
        }
        if ((i3 & 4) != 0) {
            function1 = null;
        }
        return materialDialog.m43418p(num, charSequence, function1);
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ MaterialDialog m43402s(MaterialDialog materialDialog, Integer num, CharSequence charSequence, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = null;
        }
        if ((i3 & 2) != 0) {
            charSequence = null;
        }
        if ((i3 & 4) != 0) {
            function1 = null;
        }
        return materialDialog.m43419r(num, charSequence, function1);
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ MaterialDialog m43403v(MaterialDialog materialDialog, Integer num, CharSequence charSequence, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = null;
        }
        if ((i3 & 2) != 0) {
            charSequence = null;
        }
        if ((i3 & 4) != 0) {
            function1 = null;
        }
        return materialDialog.m43421u(num, charSequence, function1);
    }

    /* JADX INFO: renamed from: w */
    private final void m43404w() {
        DialogBehavior dialogBehavior = this.dialogBehavior;
        Context context = this.windowContext;
        Integer num = this.maxWidth;
        Window window = getWindow();
        if (window == null) {
            Intrinsics.m151756v();
        }
        Intrinsics.m151740f(window, "window!!");
        dialogBehavior.mo43397g(context, window, this.view, num);
    }

    /* JADX INFO: renamed from: y */
    public static /* synthetic */ MaterialDialog m43405y(MaterialDialog materialDialog, Integer num, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = null;
        }
        if ((i3 & 2) != 0) {
            str = null;
        }
        return materialDialog.m43422x(num, str);
    }

    /* JADX INFO: renamed from: a */
    public final MaterialDialog m43406a(boolean cancelable) {
        setCancelable(cancelable);
        return this;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getAutoDismissEnabled() {
        return this.autoDismissEnabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Typeface getBodyFont() {
        return this.bodyFont;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getCancelListeners() {
        return this.cancelListeners;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.dialogBehavior.onDismiss()) {
            return;
        }
        DialogsKt.m43524a(this);
        super.dismiss();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Map getConfig() {
        return this.config;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final List getDismissListeners() {
        return this.dismissListeners;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getPreShowListeners() {
        return this.preShowListeners;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final List getShowListeners() {
        return this.showListeners;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final DialogLayout getView() {
        return this.view;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Context getWindowContext() {
        return this.windowContext;
    }

    /* JADX INFO: renamed from: l */
    public final MaterialDialog m43416l(Integer res, Integer literal) {
        MDUtil.f50860a.m43541b("maxWidth", res, literal);
        Integer num = this.maxWidth;
        boolean z2 = (num == null || num == null || num.intValue() != 0) ? false : true;
        if (res != null) {
            literal = Integer.valueOf(this.windowContext.getResources().getDimensionPixelSize(res.intValue()));
        } else if (literal == null) {
            Intrinsics.m151756v();
        }
        this.maxWidth = literal;
        if (z2) {
            m43404w();
        }
        return this;
    }

    /* JADX INFO: renamed from: n */
    public final MaterialDialog m43417n(Integer res, CharSequence text, Function1 applySettings) {
        MDUtil.f50860a.m43541b(PglCryptUtils.KEY_MESSAGE, text, res);
        this.view.getContentLayout().m43512h(this, res, text, this.bodyFont, applySettings);
        return this;
    }

    /* JADX INFO: renamed from: p */
    public final MaterialDialog m43418p(Integer res, CharSequence text, Function1 click) {
        if (click != null) {
            this.negativeListeners.add(click);
        }
        DialogActionButton dialogActionButtonM43429a = DialogActionExtKt.m43429a(this, WhichButton.NEGATIVE);
        if (res != null || text != null || !ViewsKt.m43563e(dialogActionButtonM43429a)) {
            DialogsKt.m43526c(this, dialogActionButtonM43429a, (32 & 2) != 0 ? null : res, (32 & 4) != 0 ? null : text, (32 & 8) != 0 ? 0 : android.R.string.cancel, this.buttonFont, (32 & 32) != 0 ? null : null);
        }
        return this;
    }

    /* JADX INFO: renamed from: r */
    public final MaterialDialog m43419r(Integer res, CharSequence text, Function1 click) {
        if (click != null) {
            this.neutralListeners.add(click);
        }
        DialogActionButton dialogActionButtonM43429a = DialogActionExtKt.m43429a(this, WhichButton.NEUTRAL);
        if (res != null || text != null || !ViewsKt.m43563e(dialogActionButtonM43429a)) {
            DialogsKt.m43526c(this, dialogActionButtonM43429a, (32 & 2) != 0 ? null : res, (32 & 4) != 0 ? null : text, (32 & 8) != 0 ? 0 : 0, this.buttonFont, (32 & 32) != 0 ? null : null);
        }
        return this;
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean cancelable) {
        this.cancelable = cancelable;
        super.setCancelable(cancelable);
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean cancelOnTouchOutside) {
        this.cancelOnTouchOutside = cancelOnTouchOutside;
        super.setCanceledOnTouchOutside(cancelOnTouchOutside);
    }

    @Override // android.app.Dialog
    public void show() {
        m43404w();
        DialogsKt.m43528e(this);
        this.dialogBehavior.mo43394d(this);
        super.show();
        this.dialogBehavior.mo43393c(this);
    }

    /* JADX INFO: renamed from: t */
    public final void m43420t(WhichButton which) {
        Intrinsics.m151745k(which, "which");
        int i3 = WhenMappings.f50541a[which.ordinal()];
        if (i3 == 1) {
            DialogCallbackExtKt.m43433a(this.positiveListeners, this);
            Object objM43515b = DialogListExtKt.m43515b(this);
            if (!(objM43515b instanceof DialogAdapter)) {
                objM43515b = null;
            }
            DialogAdapter dialogAdapter = (DialogAdapter) objM43515b;
            if (dialogAdapter != null) {
                dialogAdapter.mo43459e();
            }
        } else if (i3 == 2) {
            DialogCallbackExtKt.m43433a(this.negativeListeners, this);
        } else if (i3 == 3) {
            DialogCallbackExtKt.m43433a(this.neutralListeners, this);
        }
        if (this.autoDismissEnabled) {
            dismiss();
        }
    }

    /* JADX INFO: renamed from: u */
    public final MaterialDialog m43421u(Integer res, CharSequence text, Function1 click) {
        if (click != null) {
            this.positiveListeners.add(click);
        }
        DialogActionButton dialogActionButtonM43429a = DialogActionExtKt.m43429a(this, WhichButton.POSITIVE);
        if (res == null && text == null && ViewsKt.m43563e(dialogActionButtonM43429a)) {
            return this;
        }
        DialogsKt.m43526c(this, dialogActionButtonM43429a, (32 & 2) != 0 ? null : res, (32 & 4) != 0 ? null : text, (32 & 8) != 0 ? 0 : android.R.string.ok, this.buttonFont, (32 & 32) != 0 ? null : null);
        return this;
    }

    /* JADX INFO: renamed from: x */
    public final MaterialDialog m43422x(Integer res, String text) {
        MDUtil.f50860a.m43541b("title", text, res);
        DialogsKt.m43526c(this, this.view.getTitleLayout().getTitleView$core(), (32 & 2) != 0 ? null : res, (32 & 4) != 0 ? null : text, (32 & 8) != 0 ? 0 : 0, this.titleFont, (32 & 32) != 0 ? null : Integer.valueOf(R.attr.f50556j));
        return this;
    }
}
