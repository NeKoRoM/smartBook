package ru.yoomoney.sdk.kassa.payments.p472ui.view;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Resources;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.Group;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.card.MaterialCardView;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.tinkoff.decoro.MaskImpl;
import ru.tinkoff.decoro.parser.UnderscoreDigitSlotsParser;
import ru.tinkoff.decoro.watchers.MaskFormatWatcher;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;
import ru.yoomoney.sdk.kassa.payments.R;
import ru.yoomoney.sdk.kassa.payments.extensions.C27264e;
import ru.yoomoney.sdk.kassa.payments.extensions.C27270k;
import ru.yoomoney.sdk.kassa.payments.metrics.bankCard.AbstractC27294b;
import ru.yoomoney.sdk.kassa.payments.metrics.bankCard.C27295c;
import ru.yoomoney.sdk.kassa.payments.metrics.bankCard.C27296d;
import ru.yoomoney.sdk.kassa.payments.metrics.bankCard.C27297e;
import ru.yoomoney.sdk.kassa.payments.metrics.bankCard.C27298f;
import ru.yoomoney.sdk.kassa.payments.metrics.bankCard.C27299g;
import ru.yoomoney.sdk.kassa.payments.metrics.bankCard.C27300h;
import ru.yoomoney.sdk.kassa.payments.metrics.bankCard.C27301i;
import ru.yoomoney.sdk.kassa.payments.metrics.bankCard.C27302j;
import ru.yoomoney.sdk.kassa.payments.metrics.bankCard.InterfaceC27293a;
import ru.yoomoney.sdk.kassa.payments.model.C27415u;
import ru.yoomoney.sdk.kassa.payments.p469di.C27181a;
import ru.yoomoney.sdk.kassa.payments.p472ui.color.InMemoryColorSchemeRepository;
import ru.yoomoney.sdk.kassa.payments.paymentOptionInfo.C27617b;
import ru.yoomoney.sdk.kassa.payments.utils.C27868c;
import ru.yoomoney.sdk.kassa.payments.utils.C27872g;
import ru.yoomoney.sdk.kassa.payments.utils.C27873h;
import ru.yoomoney.sdk.kassa.payments.utils.C27878m;
import ru.yoomoney.sdk.kassa.payments.utils.C27880o;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0006\u0085\u0001\u0086\u0001\u0087\u0001B,\b\u0007\u0012\u0006\u0010\u007f\u001a\u00020~\u0012\f\b\u0002\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0080\u0001\u0012\t\b\u0002\u0010\u0082\u0001\u001a\u00020\u0004¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u001c\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\b\u0010\n\u001a\u00020\u0002H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\u0012\u0010\u000f\u001a\u00020\u00042\b\b\u0001\u0010\u000e\u001a\u00020\u0004H\u0003J\b\u0010\u0010\u001a\u00020\u0002H\u0002J\f\u0010\u0012\u001a\u00020\u0002*\u00020\u0011H\u0002J\f\u0010\u0013\u001a\u00020\u0002*\u00020\u0011H\u0002J0\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00112\b\b\u0001\u0010\u0017\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0002J\u001a\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u00112\b\b\u0001\u0010\u0017\u001a\u00020\u0004H\u0002J\u0010\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0011H\u0002J\f\u0010\u001f\u001a\u00020\u0002*\u00020\u001eH\u0002J\f\u0010 \u001a\u00020\u0002*\u00020\u001eH\u0002J\u0010\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0002J\u001a\u0010'\u001a\u00020\u00022\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00020$J\u0014\u0010)\u001a\u00020\u00022\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018J\u001a\u0010,\u001a\u00020\u00022\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00020$J+\u00101\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010/\u001a\u0004\u0018\u00010\u00042\b\u00100\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b1\u00102J\u001a\u00104\u001a\u00020\u00022\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00020$J\u000e\u00106\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u0006J\u000e\u00107\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-J\u0016\u00107\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-2\u0006\u00108\u001a\u00020-J\u0006\u00109\u001a\u00020\u0002J\u000e\u0010:\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-J\u0010\u0010:\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004J\u000e\u0010;\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-J\u000e\u0010>\u001a\u00020\u00022\u0006\u0010=\u001a\u00020<R\u0014\u0010@\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010C\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010G\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010I\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010HR\u0014\u0010J\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010HR\u0014\u0010K\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010HR\u0014\u0010L\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010N\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010MR\u0014\u0010O\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010MR\u0014\u0010P\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010MR\u0014\u0010R\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010T\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010MR\u0014\u0010V\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010WR\u0014\u0010Y\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010WR\u0014\u0010Z\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010WR\u001c\u0010]\u001a\n \\*\u0004\u0018\u00010[0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\"\u0010b\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u001c\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\"\u0010f\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010cR\"\u0010g\u001a\u000e\u0012\u0004\u0012\u00020-\u0012\u0004\u0012\u00020\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010cR\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010hR$\u0010k\u001a\u00020i2\u0006\u0010j\u001a\u00020i8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bk\u0010l\"\u0004\bm\u0010nR$\u0010o\u001a\u00020i2\u0006\u0010j\u001a\u00020i8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bo\u0010l\"\u0004\bp\u0010nR\u0016\u0010q\u001a\u00020i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010lR\u0016\u0010r\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010t\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bt\u0010sR\u0014\u0010u\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bu\u0010sR\u0014\u0010v\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bv\u0010sR\u0014\u0010w\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010sR\u0014\u0010x\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010z\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bz\u0010yR\u0016\u0010|\u001a\u00020{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}¨\u0006\u0088\u0001"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/view/BankCardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "setUpCardNumber", "", "bankLogo", "", "shouldIgnoreUnknown", "setBankCardIcon", "setUpExpiry", "setUpCvc", "isCardNumberCorrect", "isExpiryCorrect", "isAllFieldsCorrect", "colorRes", "getColor", "checkBankCardReady", "Landroid/widget/TextView;", "makeActive", "makeInActive", "Landroid/widget/EditText;", "editText", "title", "errorRes", "Lkotlin/Function0;", "errorPredicate", "setOnFocusChangeListenerForTitleAndEditWithErrorPredicate", "textView", "onError", "clearErrors", "Landroid/view/View;", "fadeIn", "fadeOut", "Lru/yoomoney/sdk/kassa/payments/metrics/bankCard/b;", NotificationCompat.CATEGORY_EVENT, "report", "Lkotlin/Function1;", "Lru/yoomoney/sdk/kassa/payments/model/u;", "onBankCardReady", "setOnBankCardReadyListener", "onBankCardNotReady", "setOnBankCardNotReadyListener", "Landroid/content/Intent;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnBankCardScanListener", "", BankCardViewKt.EXTRA_CARD_NUMBER, BankCardViewKt.EXTRA_EXPIRY_YEAR, BankCardViewKt.EXTRA_EXPIRY_MONTH, "setBankCardInfo", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "onPresetBankCardReady", "setOnPresetBankCardReadyListener", "isAvailable", "setChangeCardAvailable", "setCardData", "cardName", "hideAdditionalInfo", "showBankLogo", "presetBankCardInfo", "Lru/yoomoney/sdk/kassa/payments/metrics/bankCard/a;", "bankCardAnalyticsLogger", "setBankCardAnalyticsLogger", "Lcom/google/android/material/card/MaterialCardView;", "cardView", "Lcom/google/android/material/card/MaterialCardView;", "", IronSourceConstants.EVENTS_DURATION, "J", "bankCardConstraint", "Landroidx/constraintlayout/widget/ConstraintLayout;", "cardNumberEditText", "Landroid/widget/EditText;", "cardNumberEditDone", "expiryEditText", "cvcEditText", "cardNumberFullText", "Landroid/widget/TextView;", "cardNumberTitle", "expiryTitle", "cvcTitle", "Landroidx/constraintlayout/widget/Group;", "detailsGroup", "Landroidx/constraintlayout/widget/Group;", "errorTextView", "Landroid/widget/ImageView;", "bankCardLogo", "Landroid/widget/ImageView;", "cardScanView", "continueWithCardView", "clearCardNumberView", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "minExpiry", "Ljava/util/Calendar;", "Ljava/text/SimpleDateFormat;", "expiryFormat", "Ljava/text/SimpleDateFormat;", "onBankCardReadyListener", "Lkotlin/jvm/functions/Function1;", "onBankCardNotReadyListener", "Lkotlin/jvm/functions/Function0;", "onBankCardScanListener", "onPresetBankCardReadyListener", "Lru/yoomoney/sdk/kassa/payments/metrics/bankCard/a;", "Lru/yoomoney/sdk/kassa/payments/ui/view/BankCardView$CorrectnessState;", "value", "expiryCorrectnessState", "Lru/yoomoney/sdk/kassa/payments/ui/view/BankCardView$CorrectnessState;", "setExpiryCorrectnessState", "(Lru/yoomoney/sdk/kassa/payments/ui/view/BankCardView$CorrectnessState;)V", "cardCorrectnessState", "setCardCorrectnessState", "cvcCorrectnessState", "cardImageDrawable", "I", "inActiveColor", "activeColor", "errorColor", "primaryColor", "isScanBankCardAvailable", "Z", "isChangeCardAvailable", "Lru/yoomoney/sdk/kassa/payments/ui/view/BankCardView$Mode;", C14170v8.a.f104004s, "Lru/yoomoney/sdk/kassa/payments/ui/view/BankCardView$Mode;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "AutoProceedWatcher", "CorrectnessState", "Mode", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class BankCardView extends ConstraintLayout {

    @ColorInt
    private final int activeColor;

    @Nullable
    private InterfaceC27293a bankCardAnalyticsLogger;

    @NotNull
    private final ConstraintLayout bankCardConstraint;

    @NotNull
    private final ImageView bankCardLogo;

    @NotNull
    private CorrectnessState cardCorrectnessState;
    private int cardImageDrawable;

    @NotNull
    private final EditText cardNumberEditDone;

    @NotNull
    private final EditText cardNumberEditText;

    @NotNull
    private final TextView cardNumberFullText;

    @NotNull
    private final TextView cardNumberTitle;

    @NotNull
    private final ImageView cardScanView;

    @NotNull
    private final MaterialCardView cardView;

    @NotNull
    private final ImageView clearCardNumberView;

    @NotNull
    private final ImageView continueWithCardView;

    @NotNull
    private CorrectnessState cvcCorrectnessState;

    @NotNull
    private final EditText cvcEditText;

    @NotNull
    private final TextView cvcTitle;

    @NotNull
    private final Group detailsGroup;
    private final long duration;

    @ColorInt
    private final int errorColor;

    @NotNull
    private final TextView errorTextView;

    @NotNull
    private CorrectnessState expiryCorrectnessState;

    @NotNull
    private final EditText expiryEditText;

    @NotNull
    private final SimpleDateFormat expiryFormat;

    @NotNull
    private final TextView expiryTitle;

    @ColorInt
    private final int inActiveColor;
    private boolean isChangeCardAvailable;
    private final boolean isScanBankCardAvailable;
    private final Calendar minExpiry;

    @NotNull
    private Mode mode;

    @NotNull
    private Function0<Unit> onBankCardNotReadyListener;

    @NotNull
    private Function1<? super C27415u, Unit> onBankCardReadyListener;

    @NotNull
    private Function1<? super Intent, Unit> onBankCardScanListener;

    @NotNull
    private Function1<? super String, Unit> onPresetBankCardReadyListener;
    private final int primaryColor;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\n\u001a\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u0010\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u001c\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0016\u0010\u0015\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/view/BankCardView$AutoProceedWatcher;", "", "Landroid/text/Editable;", "s", "", "afterTextChanged", "Landroid/widget/TextView;", "textView", "Landroid/widget/TextView;", "", "errorRes", "I", "minLength", "Lkotlin/Function0;", "onDone", "Lkotlin/jvm/functions/Function0;", "Lkotlin/Function1;", "", "Lkotlin/jvm/functions/Function1;", "", "isCorrect", "lastValue", "Ljava/lang/String;", "<init>", "(Lru/yoomoney/sdk/kassa/payments/ui/view/BankCardView;Landroid/widget/TextView;IILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0})
    public final class AutoProceedWatcher implements TextWatcher {

        @NotNull
        private final Function1<String, Unit> afterTextChanged;
        private final int errorRes;

        @Nullable
        private final Function0<Boolean> isCorrect;

        @NotNull
        private String lastValue;
        private final int minLength;

        @NotNull
        private final Function0<Unit> onDone;

        @NotNull
        private final TextView textView;
        final /* synthetic */ BankCardView this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public AutoProceedWatcher(@NotNull BankCardView bankCardView, @StringRes TextView textView, @IntRange int i3, @NotNull int i4, @NotNull Function0<Unit> onDone, @Nullable Function1<? super String, Unit> afterTextChanged, Function0<Boolean> function0) {
            Intrinsics.m151744j(textView, "textView");
            Intrinsics.m151744j(onDone, "onDone");
            Intrinsics.m151744j(afterTextChanged, "afterTextChanged");
            this.this$0 = bankCardView;
            this.textView = textView;
            this.errorRes = i3;
            this.minLength = i4;
            this.onDone = onDone;
            this.afterTextChanged = afterTextChanged;
            this.isCorrect = function0;
            this.lastValue = "";
        }

        public /* synthetic */ AutoProceedWatcher(BankCardView bankCardView, TextView textView, int i3, int i4, Function0 function0, Function1 function1, Function0 function2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this(bankCardView, textView, i3, i4, function0, (i5 & 16) != 0 ? new Function1<String, Unit>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView.AutoProceedWatcher.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.f175455a;
                }

                public final void invoke(@NotNull String it) {
                    Intrinsics.m151744j(it, "it");
                }
            } : function1, (i5 & 32) != 0 ? null : function2);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NotNull Editable s2) {
            Intrinsics.m151744j(s2, "s");
            Intrinsics.m151744j(s2, "s");
            if (Intrinsics.m151739e(this.lastValue, s2.toString())) {
                return;
            }
            this.this$0.clearErrors(this.textView);
            this.afterTextChanged.invoke(s2.toString());
            this.lastValue = s2.toString();
            if (s2.length() >= this.minLength) {
                Function0<Boolean> function0 = this.isCorrect;
                if (function0 == null || ((Boolean) function0.invoke()).booleanValue()) {
                    this.onDone.invoke();
                } else {
                    this.this$0.onError(this.textView, this.errorRes);
                }
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@NotNull CharSequence s2, int i3, int i4, int i5) {
            Intrinsics.m151744j(s2, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@NotNull CharSequence s2, int i3, int i4, int i5) {
            Intrinsics.m151744j(s2, "s");
        }
    }

    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/view/BankCardView$CorrectnessState;", "", "(Ljava/lang/String;I)V", "NA", "CORRECT", "INCORRECT", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public enum CorrectnessState {
        NA,
        CORRECT,
        INCORRECT
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m150671d2 = {"Lru/yoomoney/sdk/kassa/payments/ui/view/BankCardView$Mode;", "", "(Ljava/lang/String;I)V", "EDIT", "PRESET", "library_metricaRealRelease"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public enum Mode {
        EDIT,
        PRESET
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CorrectnessState.values().length];
            try {
                iArr[CorrectnessState.CORRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CorrectnessState.INCORRECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BankCardView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BankCardView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public BankCardView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i3) {
        boolean z2;
        Resources resources;
        int i4;
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.minExpiry = Calendar.getInstance();
        this.expiryFormat = new SimpleDateFormat("MM/yy", Locale.US);
        this.onBankCardReadyListener = new Function1<C27415u, Unit>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$onBankCardReadyListener$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((C27415u) obj);
                return Unit.f175455a;
            }

            public final void invoke(@NotNull C27415u it) {
                Intrinsics.m151744j(it, "it");
            }
        };
        this.onBankCardNotReadyListener = new Function0<Unit>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$onBankCardNotReadyListener$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168837invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168837invoke() {
            }
        };
        this.onBankCardScanListener = new Function1<Intent, Unit>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$onBankCardScanListener$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Intent) obj);
                return Unit.f175455a;
            }

            public final void invoke(@NotNull Intent it) {
                Intrinsics.m151744j(it, "it");
            }
        };
        this.onPresetBankCardReadyListener = new Function1<String, Unit>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$onPresetBankCardReadyListener$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f175455a;
            }

            public final void invoke(@NotNull String it) {
                Intrinsics.m151744j(it, "it");
            }
        };
        CorrectnessState correctnessState = CorrectnessState.NA;
        this.expiryCorrectnessState = correctnessState;
        this.cardCorrectnessState = correctnessState;
        this.cvcCorrectnessState = correctnessState;
        this.cardImageDrawable = -1;
        int primaryColor = InMemoryColorSchemeRepository.INSTANCE.getColorScheme().getPrimaryColor();
        this.primaryColor = primaryColor;
        this.isChangeCardAvailable = true;
        this.mode = Mode.EDIT;
        C27181a.m166985a(this);
        View.inflate(context, R.layout.f191440v, this);
        this.duration = getResources().getInteger(android.R.integer.config_shortAnimTime);
        this.inActiveColor = getColor(R.color.f191131c);
        this.activeColor = getColor(R.color.f191134f);
        this.errorColor = getColor(R.color.f191130b);
        View viewFindViewById = findViewById(R.id.f191342i);
        Intrinsics.m151743i(viewFindViewById, "findViewById(R.id.bankCardConstraint)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewFindViewById;
        this.bankCardConstraint = constraintLayout;
        if (Build.VERSION.SDK_INT >= 26) {
            constraintLayout.setDefaultFocusHighlightEnabled(false);
        }
        View viewFindViewById2 = findViewById(R.id.f191388u);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(R.id.cardView)");
        this.cardView = (MaterialCardView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f191370p);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(R.id.cardNumber)");
        this.cardNumberEditText = (EditText) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.f191374q);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(R.id.cardNumberDone)");
        this.cardNumberEditDone = (EditText) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.f191274O);
        Intrinsics.m151743i(viewFindViewById5, "findViewById(R.id.expiry)");
        this.expiryEditText = (EditText) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.f191247F);
        Intrinsics.m151743i(viewFindViewById6, "findViewById(R.id.cvc)");
        this.cvcEditText = (EditText) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.f191378r);
        Intrinsics.m151743i(viewFindViewById7, "findViewById(R.id.cardNumberFull)");
        this.cardNumberFullText = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.f191382s);
        Intrinsics.m151743i(viewFindViewById8, "findViewById(R.id.cardNumberTitle)");
        this.cardNumberTitle = (TextView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.f191277P);
        Intrinsics.m151743i(viewFindViewById9, "findViewById(R.id.expiryTitle)");
        this.expiryTitle = (TextView) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.f191250G);
        Intrinsics.m151743i(viewFindViewById10, "findViewById(R.id.cvcTitle)");
        this.cvcTitle = (TextView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.f191268M);
        Intrinsics.m151743i(viewFindViewById11, "findViewById(R.id.error)");
        this.errorTextView = (TextView) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.f191262K);
        Group _init_$lambda$1 = (Group) viewFindViewById12;
        Intrinsics.m151743i(_init_$lambda$1, "_init_$lambda$1");
        C27878m.m167202a(_init_$lambda$1);
        Intrinsics.m151743i(viewFindViewById12, "findViewById<Group>(R.id…lsGroup).apply { hide() }");
        this.detailsGroup = _init_$lambda$1;
        View viewFindViewById13 = findViewById(R.id.f191338h);
        Intrinsics.m151743i(viewFindViewById13, "findViewById(R.id.bankCard)");
        this.bankCardLogo = (ImageView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.f191385t);
        Intrinsics.m151743i(viewFindViewById14, "findViewById(R.id.cardScan)");
        ImageView imageView = (ImageView) viewFindViewById14;
        this.cardScanView = imageView;
        final Intent intent = new Intent("ru.yoomoney.sdk.kassa.payments.action.SCAN_BANK_CARD");
        ActivityInfo activityInfoM166998a = C27264e.m166998a(context, intent);
        if (activityInfoM166998a != null) {
            intent.setComponent(new ComponentName(activityInfoM166998a.packageName, activityInfoM166998a.name));
            imageView.setColorFilter(primaryColor);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BankCardView.lambda$4$lambda$3$lambda$2(this.f193921b, intent, view);
                }
            });
            ViewExtensions.m166279i(imageView);
            z2 = true;
        } else {
            z2 = false;
        }
        this.isScanBankCardAvailable = z2;
        View viewFindViewById15 = findViewById(R.id.f191241D);
        Intrinsics.m151743i(viewFindViewById15, "findViewById(R.id.continueWithCard)");
        ImageView imageView2 = (ImageView) viewFindViewById15;
        this.continueWithCardView = imageView2;
        View viewFindViewById16 = findViewById(R.id.f191391v);
        Intrinsics.m151743i(viewFindViewById16, "findViewById(R.id.clear)");
        ImageView imageView3 = (ImageView) viewFindViewById16;
        this.clearCardNumberView = imageView3;
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankCardView._init_$lambda$5(this.f193923b, view);
            }
        });
        Iterator it = CollectionsKt.m151045q(imageView, imageView2, imageView3).iterator();
        while (it.hasNext()) {
            ((ImageView) it.next()).setColorFilter(this.primaryColor);
        }
        Iterator it2 = CollectionsKt.m151045q(this.cardNumberEditText, this.cardNumberEditDone, this.expiryEditText, this.cvcEditText).iterator();
        while (it2.hasNext()) {
            C27872g.m167199a((EditText) it2.next(), this.primaryColor);
        }
        EditText editText = this.cardNumberEditText;
        if (this.isScanBankCardAvailable) {
            resources = getResources();
            i4 = R.string.f191476H;
        } else {
            resources = getResources();
            i4 = R.string.f191478I;
        }
        editText.setHint(resources.getString(i4));
        if (this.isChangeCardAvailable) {
            setUpCardNumber();
            setUpExpiry();
            setUpCvc();
        }
    }

    public /* synthetic */ BankCardView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$5(BankCardView this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.report(C27297e.f192634a);
        this$0.cardNumberEditText.getText().clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkBankCardReady() throws IOException {
        if (!isAllFieldsCorrect() || this.mode != Mode.EDIT) {
            if (this.cvcEditText.length() < 3 || this.mode != Mode.PRESET) {
                this.onBankCardNotReadyListener.invoke();
                return;
            } else {
                this.cardView.requestFocus();
                this.onPresetBankCardReadyListener.invoke(this.cvcEditText.getText().toString());
                return;
            }
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(this.expiryFormat.parse(this.expiryEditText.getText().toString()));
        String string = this.cardNumberEditText.getText().toString();
        StringBuilder sb = new StringBuilder();
        int length = string.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = string.charAt(i3);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        Intrinsics.m151743i(string2, "filterTo(StringBuilder(), predicate).toString()");
        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
        String str = String.format(Locale.getDefault(), "%tm", Arrays.copyOf(new Object[]{calendar}, 1));
        Intrinsics.m151743i(str, "format(locale, format, *args)");
        C27415u c27415u = new C27415u(string2, str, String.valueOf(calendar.get(1)), this.cvcEditText.getText().toString());
        C27270k.m167008a(this);
        this.cardView.requestFocus();
        this.onBankCardReadyListener.invoke(c27415u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clearErrors(TextView textView) {
        TextView textView2 = this.errorTextView;
        Intrinsics.m151744j(textView2, "<this>");
        textView2.setVisibility(4);
        makeActive(textView);
        this.cardView.setStrokeColor(getColor(R.color.f191141m));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fadeIn(View view) {
        view.setAlpha(0.0f);
        ViewExtensions.m166279i(view);
        view.animate().alpha(1.0f).setDuration(this.duration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fadeOut(View view) {
        view.animate().alpha(0.0f).setDuration(this.duration);
        Intrinsics.m151744j(view, "<this>");
        Intrinsics.m151744j(view, "<this>");
        view.setVisibility(8);
    }

    @ColorInt
    private final int getColor(@ColorRes int colorRes) {
        return ContextCompat.getColor(getContext(), colorRes);
    }

    private final boolean isAllFieldsCorrect() {
        return isCardNumberCorrect() && isExpiryCorrect() && this.cvcEditText.length() >= 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCardNumberCorrect() throws IOException {
        String string = this.cardNumberEditText.getText().toString();
        StringBuilder sb = new StringBuilder();
        int length = string.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = string.charAt(i3);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        Intrinsics.m151743i(string2, "filterTo(StringBuilder(), predicate).toString()");
        return C27617b.m167109a(string2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isExpiryCorrect() {
        if (this.expiryEditText.length() == 5) {
            try {
                if (this.expiryFormat.parse(this.expiryEditText.getText().toString()).compareTo(this.expiryFormat.parse(BankCardViewKt.MIN_EXPIRY_DATE)) >= 0) {
                    return true;
                }
            } catch (ParseException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lambda$4$lambda$3$lambda$2(BankCardView this$0, Intent intent, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(intent, "$intent");
        this$0.report(C27302j.f192639a);
        this$0.onBankCardScanListener.invoke(intent);
    }

    private final void makeActive(TextView textView) {
        textView.setTextColor(this.activeColor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makeInActive(TextView textView) {
        textView.setTextColor(this.inActiveColor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onError(TextView textView, @StringRes int errorRes) {
        textView.setTextColor(this.errorColor);
        this.cardView.setStrokeColor(this.errorColor);
        this.errorTextView.setText(errorRes);
        ViewExtensions.m166279i(this.errorTextView);
    }

    private final void report(AbstractC27294b event) {
        InterfaceC27293a interfaceC27293a = this.bankCardAnalyticsLogger;
        if (interfaceC27293a != null) {
            interfaceC27293a.mo166970a(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBankCardIcon(@DrawableRes int bankLogo, boolean shouldIgnoreUnknown) {
        if (bankLogo == C27868c.f194144a && !shouldIgnoreUnknown) {
            this.bankCardLogo.animate().translationX(-100.0f).alpha(0.0f).setDuration(this.duration);
            this.cardNumberEditText.animate().translationX(-1.0f).setDuration(this.duration);
            this.cardNumberFullText.animate().translationX(-1.0f).setDuration(this.duration);
            this.cardImageDrawable = -1;
            return;
        }
        if (this.cardImageDrawable != bankLogo) {
            this.cardImageDrawable = bankLogo;
            ImageView imageView = this.bankCardLogo;
            imageView.setImageDrawable(ContextCompat.getDrawable(imageView.getContext(), bankLogo));
            imageView.setAlpha(0.0f);
            ViewPropertyAnimator viewPropertyAnimatorTranslationX = imageView.animate().alpha(1.0f).translationX(ViewExtensions.m166274d(imageView, R.dimen.f191154m));
            Long lValueOf = Long.valueOf(this.duration);
            if (!(this.mode == Mode.EDIT)) {
                lValueOf = null;
            }
            viewPropertyAnimatorTranslationX.setDuration(lValueOf != null ? lValueOf.longValue() : 0L);
            this.cardNumberEditText.animate().translationX(ViewExtensions.m166274d(this, R.dimen.f191154m)).setDuration(this.duration);
            this.cardNumberFullText.animate().translationX(ViewExtensions.m166274d(this, R.dimen.f191154m)).setDuration(this.duration);
        }
    }

    public static /* synthetic */ void setBankCardIcon$default(BankCardView bankCardView, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            z2 = false;
        }
        bankCardView.setBankCardIcon(i3, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCardCorrectnessState(CorrectnessState correctnessState) {
        AbstractC27294b abstractC27294b;
        int i3 = WhenMappings.$EnumSwitchMapping$0[correctnessState.ordinal()];
        if (i3 != 1) {
            abstractC27294b = i3 != 2 ? null : C27299g.f192636a;
        } else {
            abstractC27294b = C27300h.f192637a;
        }
        if (abstractC27294b != null) {
            report(abstractC27294b);
        }
        this.cardCorrectnessState = correctnessState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setExpiryCorrectnessState(CorrectnessState correctnessState) {
        BankCardView bankCardView = correctnessState == CorrectnessState.INCORRECT ? this : null;
        if (bankCardView != null) {
            bankCardView.report(C27296d.f192633a);
        }
        this.expiryCorrectnessState = correctnessState;
    }

    private final void setOnFocusChangeListenerForTitleAndEditWithErrorPredicate(final EditText editText, final TextView title, @StringRes final int errorRes, final Function0<Boolean> errorPredicate) {
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.h
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                BankCardView.m167174xd8a37e07(errorPredicate, this, title, errorRes, editText, view, z2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: setOnFocusChangeListenerForTitleAndEditWithErrorPredicate$lambda$24 */
    public static final void m167174xd8a37e07(Function0 errorPredicate, BankCardView this$0, TextView title, int i3, EditText editText, View view, boolean z2) {
        Intrinsics.m151744j(errorPredicate, "$errorPredicate");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(title, "$title");
        Intrinsics.m151744j(editText, "$editText");
        if (((Boolean) errorPredicate.invoke()).booleanValue()) {
            this$0.onError(title, i3);
            Intrinsics.m151744j(editText, "<this>");
            editText.setSelection(editText.getText().length());
        } else {
            if (!z2) {
                this$0.makeInActive(title);
                return;
            }
            Intrinsics.m151744j(editText, "<this>");
            editText.setSelection(editText.getText().length());
            this$0.makeActive(title);
        }
    }

    private final void setUpCardNumber() {
        final EditText editText = this.cardNumberEditText;
        final Function0<Boolean> function0 = new Function0<Boolean>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpCardNumber$1$cardNumberInputDone$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                this.this$0.fadeOut(editText);
                EditText editText2 = this.this$0.cardNumberEditDone;
                BankCardView bankCardView = this.this$0;
                bankCardView.fadeIn(editText2);
                editText2.setText("•••• " + StringsKt.m158070F1(StringsKt.m157963J(bankCardView.cardNumberEditText.getText().toString(), " ", "", false, 4, null), 4));
                ViewExtensions.m166279i(this.this$0.detailsGroup);
                List listQ = CollectionsKt.m151045q(this.this$0.expiryTitle, this.this$0.expiryEditText, this.this$0.cvcTitle, this.this$0.cvcEditText);
                BankCardView bankCardView2 = this.this$0;
                Iterator it = listQ.iterator();
                while (it.hasNext()) {
                    bankCardView2.fadeIn((TextView) it.next());
                }
                BankCardView bankCardView3 = this.this$0;
                bankCardView3.makeInActive(bankCardView3.cardNumberTitle);
                BankCardView bankCardView4 = this.this$0;
                bankCardView4.fadeOut(bankCardView4.cardScanView);
                BankCardView bankCardView5 = this.this$0;
                bankCardView5.fadeOut(bankCardView5.continueWithCardView);
                BankCardView bankCardView6 = this.this$0;
                bankCardView6.fadeOut(bankCardView6.clearCardNumberView);
                this.this$0.setBankCardIcon(C27868c.m167195a(editText.getText().toString()), true);
                return Boolean.valueOf((this.this$0.expiryCorrectnessState == BankCardView.CorrectnessState.CORRECT ? this.this$0.cvcEditText : this.this$0.expiryEditText).requestFocus());
            }
        };
        editText.addTextChangedListener(new AutoProceedWatcher(this, this.cardNumberTitle, R.string.f191480J, 19, new Function0<Unit>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpCardNumber$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168838invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168838invoke() {
                function0.invoke();
            }
        }, new Function1<String, Unit>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpCardNumber$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f175455a;
            }

            public final void invoke(@NotNull String it) {
                ImageView imageView;
                Intrinsics.m151744j(it, "it");
                String string = it.toString();
                StringBuilder sb = new StringBuilder();
                int length = string.length();
                for (int i3 = 0; i3 < length; i3++) {
                    char cCharAt = string.charAt(i3);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String string2 = sb.toString();
                Intrinsics.m151743i(string2, "filterTo(StringBuilder(), predicate).toString()");
                if (it.length() == 0) {
                    BankCardView bankCardView = this.this$0;
                    bankCardView.fadeOut(bankCardView.clearCardNumberView);
                    BankCardView bankCardView2 = this.this$0;
                    bankCardView2.fadeOut(bankCardView2.continueWithCardView);
                    return;
                }
                int length2 = string2.length();
                if (13 <= length2 && length2 < 16) {
                    ImageView imageView2 = this.this$0.continueWithCardView;
                    Intrinsics.m151744j(imageView2, "<this>");
                    imageView = imageView2.getVisibility() != 0 ? imageView2 : null;
                    if (imageView != null) {
                        this.this$0.fadeIn(imageView);
                    }
                    BankCardView bankCardView3 = this.this$0;
                    bankCardView3.fadeOut(bankCardView3.clearCardNumberView);
                    return;
                }
                BankCardView bankCardView4 = this.this$0;
                bankCardView4.fadeOut(bankCardView4.continueWithCardView);
                BankCardView bankCardView5 = this.this$0;
                bankCardView5.fadeOut(bankCardView5.cardScanView);
                ImageView imageView3 = this.this$0.clearCardNumberView;
                Intrinsics.m151744j(imageView3, "<this>");
                imageView = imageView3.getVisibility() != 0 ? imageView3 : null;
                if (imageView != null) {
                    this.this$0.fadeIn(imageView);
                }
            }
        }, new Function0<Boolean>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpCardNumber$1$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() throws IOException {
                boolean zIsCardNumberCorrect = this.this$0.isCardNumberCorrect();
                Boolean boolValueOf = Boolean.valueOf(zIsCardNumberCorrect);
                this.this$0.setCardCorrectnessState(zIsCardNumberCorrect ? BankCardView.CorrectnessState.CORRECT : BankCardView.CorrectnessState.INCORRECT);
                return boolValueOf;
            }
        }));
        Intrinsics.m151744j(editText, "<this>");
        new MaskFormatWatcher(MaskImpl.m165910a(new UnderscoreDigitSlotsParser().mo165940a("____ ____ ____ ____ ___"))).m165992e(editText);
        InputFilter[] filters = editText.getFilters();
        Intrinsics.m151743i(filters, "filters");
        editText.setFilters((InputFilter[]) ArraysKt.m150855J(filters, new C27873h()));
        this.cardNumberEditDone.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                BankCardView.setUpCardNumber$lambda$11$lambda$8(this.f193915a, editText, view, z2);
            }
        });
        editText.addTextChangedListener(new TextWatcher() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpCardNumber$1$5

            @NotNull
            private String lastValue = "";

            @Override // android.text.TextWatcher
            public void afterTextChanged(@NotNull Editable s2) {
                Intrinsics.m151744j(s2, "s");
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@NotNull CharSequence s2, int i3, int i4, int i5) {
                Intrinsics.m151744j(s2, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@NotNull CharSequence s2, int start, int before, int count) throws IOException {
                Intrinsics.m151744j(s2, "s");
                if ((!Intrinsics.m151739e(s2.toString(), this.lastValue) ? this : null) != null) {
                    BankCardView bankCardView = this.this$0;
                    this.lastValue = s2.toString();
                    ImageView imageView = bankCardView.cardScanView;
                    if (s2.length() != 0 || !bankCardView.isScanBankCardAvailable) {
                        imageView = null;
                    }
                    if (imageView != null) {
                        bankCardView.fadeIn(imageView);
                    }
                    BankCardView.setBankCardIcon$default(bankCardView, C27868c.m167195a(s2.toString()), false, 2, null);
                    bankCardView.checkBankCardReady();
                }
            }
        });
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.c
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                return BankCardView.setUpCardNumber$lambda$11$lambda$9(this.f193917b, function0, textView, i3, keyEvent);
            }
        });
        setOnFocusChangeListenerForTitleAndEditWithErrorPredicate(editText, this.cardNumberTitle, R.string.f191480J, new Function0<Boolean>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpCardNumber$1$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.cardCorrectnessState == BankCardView.CorrectnessState.INCORRECT);
            }
        });
        this.continueWithCardView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BankCardView.setUpCardNumber$lambda$11$lambda$10(this.f193919b, function0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpCardNumber$lambda$11$lambda$10(BankCardView this$0, Function0 cardNumberInputDone, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(cardNumberInputDone, "$cardNumberInputDone");
        this$0.report(C27298f.f192635a);
        cardNumberInputDone.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setUpCardNumber$lambda$11$lambda$8(BankCardView this$0, EditText this_with, View view, boolean z2) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(this_with, "$this_with");
        if (z2) {
            C27878m.m167202a(this$0.detailsGroup);
            this$0.fadeOut(this$0.cardNumberEditDone);
            this$0.fadeIn(this$0.cardNumberEditText);
            this$0.cardNumberEditText.requestFocus();
            this$0.fadeIn(this$0.continueWithCardView);
            this$0.clearErrors(this$0.cardNumberTitle);
            setBankCardIcon$default(this$0, C27868c.m167195a(this_with.getText().toString()), false, 2, null);
            this$0.report(C27301i.f192638a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setUpCardNumber$lambda$11$lambda$9(BankCardView this$0, Function0 cardNumberInputDone, TextView textView, int i3, KeyEvent keyEvent) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(cardNumberInputDone, "$cardNumberInputDone");
        if ((i3 != 6 && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) || !this$0.isCardNumberCorrect()) {
            return true;
        }
        cardNumberInputDone.invoke();
        return true;
    }

    private final void setUpCvc() {
        final EditText editText = this.cvcEditText;
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.g
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i3, KeyEvent keyEvent) {
                return BankCardView.setUpCvc$lambda$16$lambda$15(editText, this, textView, i3, keyEvent);
            }
        });
        editText.addTextChangedListener(new AutoProceedWatcher(this, this.cvcTitle, R.string.f191482K, 3, new Function0<Unit>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpCvc$1$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168839invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168839invoke() {
            }
        }, null, null, 48, null));
        editText.addTextChangedListener(new TextWatcher() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpCvc$1$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(@NotNull Editable s2) throws IOException {
                Intrinsics.m151744j(s2, "s");
                BankCardView bankCardView = this.this$0;
                bankCardView.clearErrors(bankCardView.cvcTitle);
                BankCardView bankCardView2 = this.this$0;
                int length = s2.length();
                bankCardView2.cvcCorrectnessState = (1 > length || length >= 3) ? BankCardView.CorrectnessState.CORRECT : BankCardView.CorrectnessState.INCORRECT;
                if (this.this$0.expiryCorrectnessState == BankCardView.CorrectnessState.INCORRECT) {
                    BankCardView bankCardView3 = this.this$0;
                    bankCardView3.onError(bankCardView3.expiryTitle, R.string.f191483L);
                }
                this.this$0.checkBankCardReady();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@NotNull CharSequence s2, int i3, int i4, int i5) {
                Intrinsics.m151744j(s2, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@NotNull CharSequence s2, int i3, int i4, int i5) {
                Intrinsics.m151744j(s2, "s");
            }
        });
        setOnFocusChangeListenerForTitleAndEditWithErrorPredicate(this.cvcEditText, this.cvcTitle, R.string.f191482K, new Function0<Boolean>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpCvc$1$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.cvcCorrectnessState == BankCardView.CorrectnessState.INCORRECT || (editText.length() != 0 && editText.length() < 3));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setUpCvc$lambda$16$lambda$15(EditText this_with, BankCardView this$0, TextView textView, int i3, KeyEvent keyEvent) throws IOException {
        Intrinsics.m151744j(this_with, "$this_with");
        Intrinsics.m151744j(this$0, "this$0");
        if (i3 != 6 && (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
            return true;
        }
        if (this_with.length() >= 3) {
            this$0.checkBankCardReady();
            return true;
        }
        this$0.cvcCorrectnessState = CorrectnessState.INCORRECT;
        this$0.report(C27295c.f192632a);
        this$0.onError(this$0.cvcTitle, R.string.f191482K);
        return true;
    }

    private final void setUpExpiry() {
        int i3 = this.minExpiry.get(1);
        int i4 = this.minExpiry.get(2);
        this.minExpiry.clear();
        this.minExpiry.set(i3, i4, 1);
        this.minExpiry.add(5, -1);
        EditText editText = this.expiryEditText;
        editText.addTextChangedListener(new AutoProceedWatcher(this, this.expiryTitle, R.string.f191483L, 5, new Function0<Unit>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpExpiry$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m168840invoke();
                return Unit.f175455a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m168840invoke() {
                this.this$0.cvcEditText.requestFocus();
            }
        }, new Function1<String, Unit>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpExpiry$1$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f175455a;
            }

            public final void invoke(@NotNull String it) {
                Intrinsics.m151744j(it, "it");
                this.this$0.setExpiryCorrectnessState(BankCardView.CorrectnessState.NA);
            }
        }, new Function0<Boolean>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpExpiry$1$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                boolean zIsExpiryCorrect = this.this$0.isExpiryCorrect();
                Boolean boolValueOf = Boolean.valueOf(zIsExpiryCorrect);
                this.this$0.setExpiryCorrectnessState(zIsExpiryCorrect ? BankCardView.CorrectnessState.CORRECT : BankCardView.CorrectnessState.INCORRECT);
                return boolValueOf;
            }
        }));
        editText.addTextChangedListener(new C27880o());
        editText.addTextChangedListener(new TextWatcher() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpExpiry$1$4
            @Override // android.text.TextWatcher
            public void afterTextChanged(@NotNull Editable s2) throws IOException {
                Intrinsics.m151744j(s2, "s");
                if (this.this$0.expiryCorrectnessState == BankCardView.CorrectnessState.NA) {
                    BankCardView bankCardView = this.this$0;
                    bankCardView.clearErrors(bankCardView.expiryTitle);
                }
                BankCardView.CorrectnessState correctnessState = this.this$0.cvcCorrectnessState;
                BankCardView.CorrectnessState correctnessState2 = BankCardView.CorrectnessState.INCORRECT;
                if (correctnessState == correctnessState2 && this.this$0.expiryCorrectnessState != correctnessState2) {
                    BankCardView bankCardView2 = this.this$0;
                    bankCardView2.onError(bankCardView2.cvcTitle, R.string.f191482K);
                }
                this.this$0.checkBankCardReady();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(@NotNull CharSequence s2, int i5, int i6, int i7) {
                Intrinsics.m151744j(s2, "s");
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@NotNull CharSequence s2, int i5, int i6, int i7) {
                Intrinsics.m151744j(s2, "s");
            }
        });
        setOnFocusChangeListenerForTitleAndEditWithErrorPredicate(editText, this.expiryTitle, R.string.f191483L, new Function0<Boolean>() { // from class: ru.yoomoney.sdk.kassa.payments.ui.view.BankCardView$setUpExpiry$1$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(this.this$0.expiryCorrectnessState == BankCardView.CorrectnessState.INCORRECT);
            }
        });
    }

    public final void hideAdditionalInfo() {
        C27878m.m167202a(this.cardNumberEditText);
        C27878m.m167202a(this.cardScanView);
        C27878m.m167202a(this.continueWithCardView);
        C27878m.m167202a(this.clearCardNumberView);
    }

    public final void presetBankCardInfo(@NotNull String cardNumber) {
        Intrinsics.m151744j(cardNumber, "cardNumber");
        this.mode = Mode.PRESET;
        this.cardNumberEditText.setText(cardNumber);
        C27878m.m167202a(this.cardNumberEditText);
        C27878m.m167202a(this.cardScanView);
        C27878m.m167202a(this.clearCardNumberView);
        makeInActive(this.cardNumberTitle);
        ViewExtensions.m166279i(this.bankCardLogo);
        EditText editText = this.cardNumberEditDone;
        editText.setText(new Regex("....").m157912j(cardNumber, "$0 "));
        makeActive(editText);
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.m26177p(this.bankCardConstraint);
        constraintSet.m26183v(R.id.f191374q, 0);
        constraintSet.m26171i(this.bankCardConstraint);
        fadeIn(editText);
        ViewExtensions.m166279i(this.cvcEditText);
        ViewExtensions.m166279i(this.cvcTitle);
        C27878m.m167202a(this.expiryTitle);
        C27878m.m167202a(this.expiryEditText);
        this.cardNumberEditDone.setEnabled(false);
    }

    public final void setBankCardAnalyticsLogger(@NotNull InterfaceC27293a bankCardAnalyticsLogger) {
        Intrinsics.m151744j(bankCardAnalyticsLogger, "bankCardAnalyticsLogger");
        this.bankCardAnalyticsLogger = bankCardAnalyticsLogger;
    }

    public final void setBankCardInfo(@Nullable String cardNumber, @Nullable Integer expiryYear, @Nullable Integer expiryMonth) {
        if (cardNumber != null) {
            this.cardNumberEditText.setText(cardNumber);
        }
        if (expiryMonth != null && expiryYear != null) {
            EditText editText = this.expiryEditText;
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            String str = String.format("%02d%02d", Arrays.copyOf(new Object[]{expiryMonth, expiryYear}, 2));
            Intrinsics.m151743i(str, "format(format, *args)");
            editText.setText(str);
        }
        (!isCardNumberCorrect() ? this.cardNumberEditText : this.cvcEditText).requestFocus();
    }

    public final void setCardData(@NotNull String cardNumber) {
        Intrinsics.m151744j(cardNumber, "cardNumber");
        TextView textView = this.cardNumberFullText;
        ViewExtensions.m166279i(textView);
        C27270k.m167010c(textView, true);
        textView.setClickable(false);
        textView.setFocusable(false);
        textView.setText(new Regex("....").m157912j(StringsKt.m157963J(cardNumber, "*", "•", false, 4, null), "$0 "));
        makeInActive(this.cardNumberTitle);
    }

    public final void setCardData(@NotNull String cardNumber, @NotNull String cardName) {
        Intrinsics.m151744j(cardNumber, "cardNumber");
        Intrinsics.m151744j(cardName, "cardName");
        TextView textView = this.cardNumberFullText;
        ViewExtensions.m166279i(textView);
        C27270k.m167010c(textView, true);
        textView.setClickable(false);
        textView.setFocusable(false);
        textView.setText(new Regex("....").m157912j(StringsKt.m157963J(cardNumber, "*", "•", false, 4, null), "$0 "));
        this.cardNumberTitle.setText(cardName);
        this.cardNumberTitle.setTextColor(getColor(R.color.f191133e));
    }

    public final void setChangeCardAvailable(boolean isAvailable) {
        this.isChangeCardAvailable = isAvailable;
    }

    public final void setOnBankCardNotReadyListener(@NotNull Function0<Unit> onBankCardNotReady) {
        Intrinsics.m151744j(onBankCardNotReady, "onBankCardNotReady");
        this.onBankCardNotReadyListener = onBankCardNotReady;
    }

    public final void setOnBankCardReadyListener(@NotNull Function1<? super C27415u, Unit> onBankCardReady) {
        Intrinsics.m151744j(onBankCardReady, "onBankCardReady");
        this.onBankCardReadyListener = onBankCardReady;
    }

    public final void setOnBankCardScanListener(@NotNull Function1<? super Intent, Unit> listener) {
        Intrinsics.m151744j(listener, "listener");
        this.onBankCardScanListener = listener;
    }

    public final void setOnPresetBankCardReadyListener(@NotNull Function1<? super String, Unit> onPresetBankCardReady) {
        Intrinsics.m151744j(onPresetBankCardReady, "onPresetBankCardReady");
        this.onPresetBankCardReadyListener = onPresetBankCardReady;
        checkBankCardReady();
    }

    public final void showBankLogo(@DrawableRes int bankLogo) {
        ViewExtensions.m166279i(this.bankCardLogo);
        setBankCardIcon(bankLogo, true);
    }

    public final void showBankLogo(@NotNull String cardNumber) {
        Intrinsics.m151744j(cardNumber, "cardNumber");
        ViewExtensions.m166279i(this.bankCardLogo);
        setBankCardIcon(C27868c.m167195a(cardNumber), true);
    }
}
