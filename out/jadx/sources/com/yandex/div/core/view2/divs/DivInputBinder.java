package com.yandex.div.core.view2.divs;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.text.method.DigitsKeyListener;
import android.text.method.KeyListener;
import android.view.View;
import android.widget.EditText;
import androidx.core.view.ViewCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.Disposable;
import com.yandex.div.core.actions.DivActionTypedUtilsKt;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.expression.variables.TwoWayStringVariableBinder;
import com.yandex.div.core.state.DivStatePath;
import com.yandex.div.core.util.AccessibilityStateProvider;
import com.yandex.div.core.util.DivDataExtensionsKt;
import com.yandex.div.core.util.ReleasablesKt;
import com.yandex.div.core.util.mask.BaseInputMask;
import com.yandex.div.core.util.mask.CurrencyInputMask;
import com.yandex.div.core.util.mask.FixedLengthInputMask;
import com.yandex.div.core.util.mask.PhoneInputMask;
import com.yandex.div.core.util.mask.PhoneInputMaskKt;
import com.yandex.div.core.util.validator.ExpressionValidator;
import com.yandex.div.core.util.validator.RegexValidator;
import com.yandex.div.core.util.validator.ValidatorItemData;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivTypefaceResolver;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.DivViewIdProvider;
import com.yandex.div.core.view2.divs.widgets.DivInputView;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.core.view2.reuse.InputFocusTracker;
import com.yandex.div.internal.Assert;
import com.yandex.div.internal.KAssert;
import com.yandex.div.internal.core.VariableMutationHandler;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div2.DivAlignmentHorizontal;
import com.yandex.div2.DivAlignmentVertical;
import com.yandex.div2.DivCurrencyInputMask;
import com.yandex.div2.DivFixedLengthInputMask;
import com.yandex.div2.DivFontWeight;
import com.yandex.div2.DivInput;
import com.yandex.div2.DivInputMask;
import com.yandex.div2.DivInputMaskBase;
import com.yandex.div2.DivInputValidator;
import com.yandex.div2.DivInputValidatorExpression;
import com.yandex.div2.DivInputValidatorRegex;
import com.yandex.div2.DivPhoneInputMask;
import com.yandex.div2.DivSizeUnit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.PatternSyntaxException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0018\u001a\u00020\u0017*\u00020\u00032\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001a\u001a\u00020\u0017*\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010 \u001a\u00020\u0017*\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b \u0010!J-\u0010\"\u001a\u00020\u0017*\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\"\u0010#J#\u0010%\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010&J#\u0010(\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b(\u0010&J#\u0010)\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b)\u0010&J#\u0010*\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b*\u0010&J#\u0010+\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b+\u0010&J#\u0010,\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b,\u0010&J#\u0010-\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b-\u0010&J#\u0010.\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b.\u0010&J#\u0010/\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b/\u0010&J#\u00100\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b0\u0010&J#\u00101\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b1\u0010&J\u001b\u00105\u001a\u00020\u0017*\u0002022\u0006\u00104\u001a\u000203H\u0002¢\u0006\u0004\b5\u00106J#\u00107\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b7\u0010&J#\u00108\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b8\u0010&J3\u0010=\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;H\u0002¢\u0006\u0004\b=\u0010>J+\u0010?\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010:\u001a\u000209H\u0002¢\u0006\u0004\b?\u0010@J%\u0010E\u001a\u0004\u0018\u00010D*\u00020A2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bE\u0010FJ3\u0010J\u001a\u00020\u0017*\u00020D2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010:\u001a\u0002092\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\bJ\u0010KJ+\u0010N\u001a\u00020\u0017*\u00020D2\u0006\u0010:\u001a\u0002092\u0006\u0010I\u001a\u00020\u00032\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJA\u0010S\u001a\u00020\u0017*\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010:\u001a\u0002092\u0014\u0010R\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010Q\u0012\u0004\u0012\u00020\u00170PH\u0002¢\u0006\u0004\bS\u0010TJ/\u0010V\u001a\u00020\u00172\u0006\u0010U\u001a\u00020\u001c2\u0006\u0010I\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\bV\u0010WR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010a¨\u0006b"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivInputBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivInput;", "Lcom/yandex/div/core/view2/divs/widgets/DivInputView;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/view2/DivTypefaceResolver;", "typefaceResolver", "Lcom/yandex/div/core/expression/variables/TwoWayStringVariableBinder;", "variableBinder", "Lcom/yandex/div/core/util/AccessibilityStateProvider;", "accessibilityStateProvider", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/view2/DivTypefaceResolver;Lcom/yandex/div/core/expression/variables/TwoWayStringVariableBinder;Lcom/yandex/div/core/util/AccessibilityStateProvider;Lcom/yandex/div/core/view2/errors/ErrorCollectors;)V", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "horizontalAlignment", "Lcom/yandex/div2/DivAlignmentVertical;", "verticalAlignment", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "", "B", "(Lcom/yandex/div/core/view2/divs/widgets/DivInputView;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", CampaignEx.JSON_KEY_AD_K, "(Lcom/yandex/div/core/view2/divs/widgets/DivInputView;Lcom/yandex/div2/DivAlignmentHorizontal;Lcom/yandex/div2/DivAlignmentVertical;)V", "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "newDiv", "oldDiv", "o", "(Lcom/yandex/div/core/view2/divs/widgets/DivInputView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivInput;Lcom/yandex/div2/DivInput;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "j", "(Lcom/yandex/div/core/view2/divs/widgets/DivInputView;Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div2/DivInput;Lcom/yandex/div2/DivInput;)V", TtmlNode.TAG_DIV, TtmlNode.TAG_P, "(Lcom/yandex/div/core/view2/divs/widgets/DivInputView;Lcom/yandex/div2/DivInput;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "h", "D", "l", "C", "v", "y", "x", "s", "r", CampaignEx.JSON_KEY_AD_Q, "u", "Landroid/widget/EditText;", "Lcom/yandex/div2/DivInput$KeyboardType;", "type", "i", "(Landroid/widget/EditText;Lcom/yandex/div2/DivInput$KeyboardType;)V", "z", "t", "Lcom/yandex/div/core/view2/Div2View;", "divView", "Lcom/yandex/div/core/state/DivStatePath;", "path", "A", "(Lcom/yandex/div/core/view2/divs/widgets/DivInputView;Lcom/yandex/div2/DivInput;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/core/state/DivStatePath;)V", "E", "(Lcom/yandex/div/core/view2/divs/widgets/DivInputView;Lcom/yandex/div2/DivInput;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/Div2View;)V", "Lcom/yandex/div2/DivInputValidator;", "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "Lcom/yandex/div/core/util/validator/ValidatorItemData;", "F", "(Lcom/yandex/div2/DivInputValidator;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/errors/ErrorCollector;)Lcom/yandex/div/core/util/validator/ValidatorItemData;", "", "newValue", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lcom/yandex/div/core/util/validator/ValidatorItemData;Ljava/lang/String;Lcom/yandex/div/core/view2/divs/widgets/DivInputView;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;)V", "", "isValid", "m", "(Lcom/yandex/div/core/util/validator/ValidatorItemData;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/core/view2/divs/widgets/DivInputView;Z)V", "Lkotlin/Function1;", "Lcom/yandex/div/core/util/mask/BaseInputMask;", "onMaskUpdate", "w", "(Lcom/yandex/div/core/view2/divs/widgets/DivInputView;Lcom/yandex/div2/DivInput;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/core/view2/Div2View;Lkotlin/jvm/functions/Function1;)V", "context", C13832nb.f102296q, "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivInputView;Lcom/yandex/div2/DivInput;Lcom/yandex/div/core/state/DivStatePath;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/DivTypefaceResolver;", "c", "Lcom/yandex/div/core/expression/variables/TwoWayStringVariableBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/util/AccessibilityStateProvider;", "e", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
@SourceDebugExtension
public final class DivInputBinder implements DivViewBinder<DivInput, DivInputView> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivTypefaceResolver typefaceResolver;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TwoWayStringVariableBinder variableBinder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AccessibilityStateProvider accessibilityStateProvider;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ErrorCollectors errorCollectors;

    @Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f133194a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f133195b;

        static {
            int[] iArr = new int[DivAlignmentHorizontal.values().length];
            try {
                iArr[DivAlignmentHorizontal.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DivAlignmentHorizontal.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DivAlignmentHorizontal.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DivAlignmentHorizontal.START.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DivAlignmentHorizontal.END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f133194a = iArr;
            int[] iArr2 = new int[DivInput.KeyboardType.values().length];
            try {
                iArr2[DivInput.KeyboardType.SINGLE_LINE_TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[DivInput.KeyboardType.MULTI_LINE_TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[DivInput.KeyboardType.EMAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[DivInput.KeyboardType.URI.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[DivInput.KeyboardType.NUMBER.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[DivInput.KeyboardType.PHONE.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[DivInput.KeyboardType.PASSWORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            f133195b = iArr2;
        }
    }

    public DivInputBinder(DivBaseBinder baseBinder, DivTypefaceResolver typefaceResolver, TwoWayStringVariableBinder variableBinder, AccessibilityStateProvider accessibilityStateProvider, ErrorCollectors errorCollectors) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(typefaceResolver, "typefaceResolver");
        Intrinsics.m151744j(variableBinder, "variableBinder");
        Intrinsics.m151744j(accessibilityStateProvider, "accessibilityStateProvider");
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        this.baseBinder = baseBinder;
        this.typefaceResolver = typefaceResolver;
        this.variableBinder = variableBinder;
        this.accessibilityStateProvider = accessibilityStateProvider;
        this.errorCollectors = errorCollectors;
    }

    /* JADX INFO: renamed from: A */
    private final void m121720A(final DivInputView divInputView, DivInput divInput, ExpressionResolver expressionResolver, final Div2View div2View, DivStatePath divStatePath) {
        String rawTextVariable;
        DivInputMaskBase divInputMaskBaseM126856b;
        divInputView.m122310q();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        m121748w(divInputView, divInput, expressionResolver, div2View, new Function1<BaseInputMask, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121769b(BaseInputMask baseInputMask) {
                objectRef.f175969b = baseInputMask;
                if (baseInputMask != null) {
                    DivInputView divInputView2 = divInputView;
                    divInputView2.setText(baseInputMask.m120842q());
                    divInputView2.setSelection(baseInputMask.getCursorPosition());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121769b((BaseInputMask) obj);
                return Unit.f175455a;
            }
        });
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        DivInputMask divInputMask = divInput.mask;
        if (divInputMask == null) {
            rawTextVariable = divInput.textVariable;
        } else if (divInputMask == null || (divInputMaskBaseM126856b = divInputMask.m126856b()) == null || (rawTextVariable = divInputMaskBaseM126856b.getRawTextVariable()) == null) {
            return;
        } else {
            objectRef2.f175969b = divInput.textVariable;
        }
        final Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeText$setSecondVariable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.f175455a;
            }

            public final void invoke(String value) {
                Intrinsics.m151744j(value, "value");
                Object obj = objectRef2.f175969b;
                if (obj != null) {
                    div2View.m121003m0((String) obj, value);
                }
            }
        };
        divInputView.mo120776c(this.variableBinder.m120482a(div2View, rawTextVariable, new TwoWayStringVariableBinder.Callbacks() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeText$callbacks$1
            @Override // com.yandex.div.core.expression.variables.TwoWayVariableBinder.Callbacks
            /* JADX INFO: renamed from: b */
            public void mo120484b(final Function1 valueUpdater) {
                Intrinsics.m151744j(valueUpdater, "valueUpdater");
                final DivInputView divInputView2 = divInputView;
                final Ref.ObjectRef objectRef3 = objectRef;
                final Function1 function2 = function1;
                divInputView2.m122308o(new Function1<Editable, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeText$callbacks$1$setViewStateChangeListener$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m121771b(Editable editable) {
                        String string;
                        String strM120841p;
                        String strI;
                        String string2;
                        String str = "";
                        if (editable == null || (string = editable.toString()) == null) {
                            string = "";
                        }
                        BaseInputMask baseInputMask = (BaseInputMask) objectRef3.f175969b;
                        if (baseInputMask != null) {
                            DivInputView divInputView3 = divInputView2;
                            Function1 function3 = function2;
                            if (!Intrinsics.m151739e(baseInputMask.m120842q(), string)) {
                                Editable text = divInputView3.getText();
                                if (text != null && (string2 = text.toString()) != null) {
                                    str = string2;
                                }
                                baseInputMask.mo120830a(str, Integer.valueOf(divInputView3.getSelectionStart()));
                                divInputView3.setText(baseInputMask.m120842q());
                                divInputView3.setSelection(baseInputMask.getCursorPosition());
                                function3.invoke(baseInputMask.m120842q());
                            }
                        }
                        BaseInputMask baseInputMask2 = (BaseInputMask) objectRef3.f175969b;
                        if (baseInputMask2 != null && (strM120841p = baseInputMask2.m120841p()) != null && (strI = StringsKt.m157962I(strM120841p, ',', '.', false, 4, null)) != null) {
                            string = strI;
                        }
                        valueUpdater.invoke(string);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m121771b((Editable) obj);
                        return Unit.f175455a;
                    }
                });
            }

            @Override // com.yandex.div.core.expression.variables.TwoWayVariableBinder.Callbacks
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo120483a(String value) {
                BaseInputMask baseInputMask = (BaseInputMask) objectRef.f175969b;
                if (baseInputMask != null) {
                    Function1 function2 = function1;
                    baseInputMask.mo120844s(value == null ? "" : value);
                    function2.invoke(baseInputMask.m120842q());
                    String strM120842q = baseInputMask.m120842q();
                    if (strM120842q != null) {
                        value = strM120842q;
                    }
                }
                divInputView.setText(value);
            }
        }, divStatePath));
        m121724E(divInputView, divInput, expressionResolver, div2View);
    }

    /* JADX INFO: renamed from: B */
    private final void m121721B(final DivInputView divInputView, final Expression expression, final Expression expression2, final ExpressionResolver expressionResolver) {
        m121737k(divInputView, (DivAlignmentHorizontal) expression.mo124184c(expressionResolver), (DivAlignmentVertical) expression2.mo124184c(expressionResolver));
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeTextAlignment$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121772b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133262g.m121737k(divInputView, (DivAlignmentHorizontal) expression.mo124184c(expressionResolver), (DivAlignmentVertical) expression2.mo124184c(expressionResolver));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121772b(obj);
                return Unit.f175455a;
            }
        };
        divInputView.mo120776c(expression.mo124186f(expressionResolver, function1));
        divInputView.mo120776c(expression2.mo124186f(expressionResolver, function1));
    }

    /* JADX INFO: renamed from: C */
    private final void m121722C(final DivInputView divInputView, final DivInput divInput, final ExpressionResolver expressionResolver) {
        divInputView.mo120776c(divInput.textColor.mo124187g(expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeTextColor$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121773b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                divInputView.setTextColor(((Number) divInput.textColor.mo124184c(expressionResolver)).intValue());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121773b(obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: D */
    private final void m121723D(final DivInputView divInputView, final DivInput divInput, final ExpressionResolver expressionResolver) {
        Disposable disposableMo124187g;
        m121738l(divInputView, divInput, expressionResolver);
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeTypeface$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121774b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133270g.m121738l(divInputView, divInput, expressionResolver);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121774b(obj);
                return Unit.f175455a;
            }
        };
        Expression expression = divInput.fontFamily;
        if (expression != null && (disposableMo124187g = expression.mo124187g(expressionResolver, function1)) != null) {
            divInputView.mo120776c(disposableMo124187g);
        }
        divInputView.mo120776c(divInput.fontWeight.mo124186f(expressionResolver, function1));
        Expression expression2 = divInput.fontWeightValue;
        divInputView.mo120776c(expression2 != null ? expression2.mo124186f(expressionResolver, function1) : null);
    }

    /* JADX INFO: renamed from: E */
    private final void m121724E(final DivInputView divInputView, final DivInput divInput, final ExpressionResolver expressionResolver, final Div2View div2View) {
        final ArrayList arrayList = new ArrayList();
        final ErrorCollector errorCollectorM122383a = this.errorCollectors.m122383a(div2View.getDataTag(), div2View.getDivData());
        final Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeValidators$revalidateExpressionValidator$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121777b(int i3) {
                this.f133288g.m121726G((ValidatorItemData) arrayList.get(i3), String.valueOf(divInputView.getText()), divInputView, div2View, expressionResolver);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121777b(((Number) obj).intValue());
                return Unit.f175455a;
            }
        };
        divInputView.addTextChangedListener(new TextWatcher() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeValidators$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                if (s2 != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        this.m121726G((ValidatorItemData) it.next(), String.valueOf(divInputView.getText()), divInputView, div2View, expressionResolver);
                    }
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        Function1<Object, Unit> function2 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeValidators$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121776b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                arrayList.clear();
                List list = divInput.validators;
                if (list != null) {
                    DivInputBinder divInputBinder = this;
                    ExpressionResolver expressionResolver2 = expressionResolver;
                    ErrorCollector errorCollector = errorCollectorM122383a;
                    List list2 = arrayList;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ValidatorItemData validatorItemDataM121725F = divInputBinder.m121725F((DivInputValidator) it.next(), expressionResolver2, errorCollector);
                        if (validatorItemDataM121725F != null) {
                            list2.add(validatorItemDataM121725F);
                        }
                    }
                    List list3 = arrayList;
                    DivInputBinder divInputBinder2 = this;
                    DivInputView divInputView2 = divInputView;
                    Div2View div2View2 = div2View;
                    ExpressionResolver expressionResolver3 = expressionResolver;
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        divInputBinder2.m121726G((ValidatorItemData) it2.next(), String.valueOf(divInputView2.getText()), divInputView2, div2View2, expressionResolver3);
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121776b(obj);
                return Unit.f175455a;
            }
        };
        List list = divInput.validators;
        if (list != null) {
            final int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                DivInputValidator divInputValidator = (DivInputValidator) obj;
                if (divInputValidator instanceof DivInputValidator.Regex) {
                    DivInputValidator.Regex regex = (DivInputValidator.Regex) divInputValidator;
                    divInputView.mo120776c(regex.getValue().pattern.mo124186f(expressionResolver, function2));
                    divInputView.mo120776c(regex.getValue().labelId.mo124186f(expressionResolver, function2));
                    divInputView.mo120776c(regex.getValue().allowEmpty.mo124186f(expressionResolver, function2));
                } else {
                    if (!(divInputValidator instanceof DivInputValidator.Expression)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    DivInputValidator.Expression expression = (DivInputValidator.Expression) divInputValidator;
                    divInputView.mo120776c(expression.getValue().condition.mo124186f(expressionResolver, new Function1<Boolean, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeValidators$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m121775b(boolean z2) {
                            function1.invoke(Integer.valueOf(i3));
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            m121775b(((Boolean) obj2).booleanValue());
                            return Unit.f175455a;
                        }
                    }));
                    divInputView.mo120776c(expression.getValue().labelId.mo124186f(expressionResolver, function2));
                    divInputView.mo120776c(expression.getValue().allowEmpty.mo124186f(expressionResolver, function2));
                }
                i3 = i4;
            }
        }
        function2.invoke(Unit.f175455a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public final ValidatorItemData m121725F(DivInputValidator divInputValidator, final ExpressionResolver expressionResolver, ErrorCollector errorCollector) {
        if (!(divInputValidator instanceof DivInputValidator.Regex)) {
            if (!(divInputValidator instanceof DivInputValidator.Expression)) {
                throw new NoWhenBranchMatchedException();
            }
            final DivInputValidatorExpression value = ((DivInputValidator.Expression) divInputValidator).getValue();
            return new ValidatorItemData(new ExpressionValidator(((Boolean) value.allowEmpty.mo124184c(expressionResolver)).booleanValue(), new Function0<Boolean>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$toValidatorDataItem$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Boolean invoke() {
                    return (Boolean) value.condition.mo124184c(expressionResolver);
                }
            }), value.variable, (String) value.labelId.mo124184c(expressionResolver));
        }
        DivInputValidatorRegex value2 = ((DivInputValidator.Regex) divInputValidator).getValue();
        try {
            return new ValidatorItemData(new RegexValidator(new Regex((String) value2.pattern.mo124184c(expressionResolver)), ((Boolean) value2.allowEmpty.mo124184c(expressionResolver)).booleanValue()), value2.variable, (String) value2.labelId.mo124184c(expressionResolver));
        } catch (PatternSyntaxException e3) {
            errorCollector.m122380e(new IllegalArgumentException("Invalid regex pattern '" + e3.getPattern() + '\'', e3));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final void m121726G(ValidatorItemData validatorItemData, String str, DivInputView divInputView, Div2View div2View, ExpressionResolver expressionResolver) {
        boolean zMo120909b = validatorItemData.getValidator().mo120909b(str);
        VariableMutationHandler.INSTANCE.m123292d(div2View, validatorItemData.getVariableName(), String.valueOf(zMo120909b), expressionResolver);
        m121739m(validatorItemData, div2View, divInputView, zMo120909b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m121734h(DivInputView divInputView, DivInput divInput, ExpressionResolver expressionResolver) {
        int i3;
        long jLongValue = ((Number) divInput.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124184c(expressionResolver)).longValue();
        long j3 = jLongValue >> 31;
        if (j3 == 0 || j3 == -1) {
            i3 = (int) jLongValue;
        } else {
            KAssert kAssert = KAssert.f135472a;
            if (Assert.m123228q()) {
                Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
            }
            i3 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
        }
        BaseDivViewExtensionsKt.m121370j(divInputView, i3, (DivSizeUnit) divInput.fontSizeUnit.mo124184c(expressionResolver));
        BaseDivViewExtensionsKt.m121380o(divInputView, ((Number) divInput.letterSpacing.mo124184c(expressionResolver)).doubleValue(), i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final void m121735i(EditText editText, DivInput.KeyboardType keyboardType) {
        int i3;
        switch (WhenMappings.f133195b[keyboardType.ordinal()]) {
            case 1:
                i3 = 1;
                break;
            case 2:
                i3 = 131073;
                break;
            case 3:
                i3 = 33;
                break;
            case 4:
                i3 = 17;
                break;
            case 5:
                i3 = 12290;
                break;
            case 6:
                i3 = 3;
                break;
            case 7:
                i3 = TsExtractor.TS_STREAM_TYPE_AC3;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        editText.setInputType(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m121736j(DivInputView divInputView, BindingContext bindingContext, DivInput divInput, DivInput divInput2) {
        Drawable nativeBackground;
        Drawable drawable;
        Expression expression;
        ExpressionResolver expressionResolver = bindingContext.getExpressionResolver();
        DivInput.NativeInterface nativeInterface = divInput.nativeInterface;
        int iIntValue = (nativeInterface == null || (expression = nativeInterface.color) == null) ? 0 : ((Number) expression.mo124184c(expressionResolver)).intValue();
        if (iIntValue == 0 || (nativeBackground = divInputView.getNativeBackground()) == null) {
            drawable = null;
        } else {
            nativeBackground.setTint(iIntValue);
            drawable = nativeBackground;
        }
        this.baseBinder.m121554x(bindingContext, divInputView, divInput, divInput2, ReleasablesKt.m120807a(divInputView), drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final void m121737k(DivInputView divInputView, DivAlignmentHorizontal divAlignmentHorizontal, DivAlignmentVertical divAlignmentVertical) {
        divInputView.setGravity(BaseDivViewExtensionsKt.m121333L(divAlignmentHorizontal, divAlignmentVertical));
        int i3 = divAlignmentHorizontal == null ? -1 : WhenMappings.f133194a[divAlignmentHorizontal.ordinal()];
        int i4 = 5;
        if (i3 != 1) {
            if (i3 == 2) {
                i4 = 4;
            } else if (i3 == 3 || (i3 != 4 && i3 == 5)) {
                i4 = 6;
            }
        }
        divInputView.setTextAlignment(i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m121738l(DivInputView divInputView, DivInput divInput, ExpressionResolver expressionResolver) {
        DivTypefaceResolver divTypefaceResolver = this.typefaceResolver;
        Expression expression = divInput.fontFamily;
        String str = expression != null ? (String) expression.mo124184c(expressionResolver) : null;
        DivFontWeight divFontWeight = (DivFontWeight) divInput.fontWeight.mo124184c(expressionResolver);
        Expression expression2 = divInput.fontWeightValue;
        divInputView.setTypeface(divTypefaceResolver.m121096a(str, divFontWeight, expression2 != null ? (Long) expression2.mo124184c(expressionResolver) : null));
    }

    /* JADX INFO: renamed from: m */
    private final void m121739m(final ValidatorItemData validatorItemData, Div2View div2View, final DivInputView divInputView, final boolean z2) {
        final IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Can't find label with id '" + validatorItemData.getLabelId() + '\'');
        final ErrorCollector errorCollectorM122383a = this.errorCollectors.m122383a(div2View.getDataTag(), div2View.getDivData());
        final DivViewIdProvider divViewIdProviderMo120212g = div2View.getViewComponent().mo120212g();
        if (!ViewCompat.m27910Z(divInputView) || divInputView.isLayoutRequested()) {
            divInputView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$attachAccessibility$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    Intrinsics.m151744j(view, "view");
                    view.removeOnLayoutChangeListener(this);
                    int iM121143a = divViewIdProviderMo120212g.m121143a(validatorItemData.getLabelId());
                    if (iM121143a == -1) {
                        errorCollectorM122383a.m122380e(illegalArgumentException);
                        return;
                    }
                    View viewFindViewById = divInputView.getRootView().findViewById(iM121143a);
                    if (viewFindViewById != null) {
                        viewFindViewById.setLabelFor(z2 ? -1 : divInputView.getId());
                    } else {
                        errorCollectorM122383a.m122380e(illegalArgumentException);
                    }
                }
            });
            return;
        }
        int iM121143a = divViewIdProviderMo120212g.m121143a(validatorItemData.getLabelId());
        if (iM121143a == -1) {
            errorCollectorM122383a.m122380e(illegalArgumentException);
            return;
        }
        View viewFindViewById = divInputView.getRootView().findViewById(iM121143a);
        if (viewFindViewById != null) {
            viewFindViewById.setLabelFor(z2 ? -1 : divInputView.getId());
        } else {
            errorCollectorM122383a.m122380e(illegalArgumentException);
        }
    }

    /* JADX INFO: renamed from: o */
    private final void m121740o(final DivInputView divInputView, final BindingContext bindingContext, final DivInput divInput, final DivInput divInput2, ExpressionResolver expressionResolver) {
        Expression expression;
        Disposable disposableMo124187g = null;
        if (DivDataExtensionsKt.m120738j(divInput.nativeInterface, divInput2 != null ? divInput2.nativeInterface : null)) {
            return;
        }
        m121736j(divInputView, bindingContext, divInput, divInput2);
        if (DivDataExtensionsKt.m120719C(divInput.nativeInterface)) {
            return;
        }
        DivInput.NativeInterface nativeInterface = divInput.nativeInterface;
        if (nativeInterface != null && (expression = nativeInterface.color) != null) {
            disposableMo124187g = expression.mo124187g(expressionResolver, new Function1<Integer, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeBackground$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121753b(int i3) {
                    this.f133202g.m121736j(divInputView, bindingContext, divInput, divInput2);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m121753b(((Number) obj).intValue());
                    return Unit.f175455a;
                }
            });
        }
        divInputView.mo120776c(disposableMo124187g);
    }

    /* JADX INFO: renamed from: p */
    private final void m121741p(final DivInputView divInputView, final DivInput divInput, final ExpressionResolver expressionResolver) {
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeFontSize$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121754b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133207g.m121734h(divInputView, divInput, expressionResolver);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121754b(obj);
                return Unit.f175455a;
            }
        };
        divInputView.mo120776c(divInput.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.ATTR_TTS_FONT_SIZE java.lang.String.mo124187g(expressionResolver, function1));
        divInputView.mo120776c(divInput.letterSpacing.mo124186f(expressionResolver, function1));
        divInputView.mo120776c(divInput.fontSizeUnit.mo124186f(expressionResolver, function1));
    }

    /* JADX INFO: renamed from: q */
    private final void m121742q(final DivInputView divInputView, DivInput divInput, final ExpressionResolver expressionResolver) {
        final Expression expression = divInput.highlightColor;
        if (expression == null) {
            return;
        }
        divInputView.mo120776c(expression.mo124187g(expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeHighlightColor$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121755b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                divInputView.setHighlightColor(((Number) expression.mo124184c(expressionResolver)).intValue());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121755b(obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: r */
    private final void m121743r(final DivInputView divInputView, final DivInput divInput, final ExpressionResolver expressionResolver) {
        divInputView.mo120776c(divInput.hintColor.mo124187g(expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeHintColor$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121756b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                divInputView.setHintTextColor(((Number) divInput.hintColor.mo124184c(expressionResolver)).intValue());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121756b(obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: s */
    private final void m121744s(final DivInputView divInputView, DivInput divInput, final ExpressionResolver expressionResolver) {
        final Expression expression = divInput.hintText;
        if (expression == null) {
            return;
        }
        divInputView.mo120776c(expression.mo124187g(expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeHintText$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121757b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                divInputView.setInputHint((String) expression.mo124184c(expressionResolver));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121757b(obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: t */
    private final void m121745t(final DivInputView divInputView, DivInput divInput, ExpressionResolver expressionResolver) {
        divInputView.mo120776c(divInput.isEnabled.mo124187g(expressionResolver, new Function1<Boolean, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeIsEnabled$callback$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121758b(boolean z2) {
                if (!z2 && divInputView.isFocused()) {
                    DivActionTypedUtilsKt.m120133a(divInputView);
                }
                divInputView.setEnabled$div_release(z2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121758b(((Boolean) obj).booleanValue());
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: u */
    private final void m121746u(final DivInputView divInputView, DivInput divInput, ExpressionResolver expressionResolver) {
        divInputView.mo120776c(divInput.keyboardType.mo124187g(expressionResolver, new Function1<DivInput.KeyboardType, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeKeyboardType$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121759b(DivInput.KeyboardType type) {
                Intrinsics.m151744j(type, "type");
                this.f133221g.m121735i(divInputView, type);
                divInputView.setHorizontallyScrolling(type != DivInput.KeyboardType.MULTI_LINE_TEXT);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121759b((DivInput.KeyboardType) obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: v */
    private final void m121747v(final DivInputView divInputView, DivInput divInput, final ExpressionResolver expressionResolver) {
        final DivSizeUnit divSizeUnit = (DivSizeUnit) divInput.fontSizeUnit.mo124184c(expressionResolver);
        final Expression expression = divInput.lineHeight;
        if (expression == null) {
            BaseDivViewExtensionsKt.m121382p(divInputView, null, divSizeUnit);
        } else {
            divInputView.mo120776c(expression.mo124187g(expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeLineHeight$callback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m121760b(Object obj) {
                    Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                    BaseDivViewExtensionsKt.m121382p(divInputView, (Long) expression.mo124184c(expressionResolver), divSizeUnit);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m121760b(obj);
                    return Unit.f175455a;
                }
            }));
        }
    }

    /* JADX INFO: renamed from: w */
    private final void m121748w(final DivInputView divInputView, final DivInput divInput, final ExpressionResolver expressionResolver, Div2View div2View, final Function1 function1) {
        Expression expression;
        Disposable disposableMo124186f;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final ErrorCollector errorCollectorM122383a = this.errorCollectors.m122383a(div2View.getDataTag(), div2View.getDivData());
        final KeyListener keyListener = divInputView.getKeyListener();
        final Function2<Exception, Function0<? extends Unit>, Unit> function2 = new Function2<Exception, Function0<? extends Unit>, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeMask$catchCommonMaskException$1
            {
                super(2);
            }

            /* JADX INFO: renamed from: b */
            public final void m121761b(Exception exception, Function0 other) {
                Intrinsics.m151744j(exception, "exception");
                Intrinsics.m151744j(other, "other");
                if (!(exception instanceof PatternSyntaxException)) {
                    other.invoke();
                    return;
                }
                errorCollectorM122383a.m122380e(new IllegalArgumentException("Invalid regex pattern '" + ((PatternSyntaxException) exception).getPattern() + "'."));
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                m121761b((Exception) obj, (Function0) obj2);
                return Unit.f175455a;
            }
        };
        Function1<Object, Unit> function3 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeMask$updateMaskData$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121762b(Object obj) {
                BaseInputMask baseInputMask;
                Locale locale;
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivInputMask divInputMask = divInput.mask;
                BaseInputMask phoneInputMask = null;
                DivInputMaskBase divInputMaskBaseM126856b = divInputMask != null ? divInputMask.m126856b() : null;
                Ref.ObjectRef objectRef2 = objectRef;
                if (divInputMaskBaseM126856b instanceof DivFixedLengthInputMask) {
                    divInputView.setKeyListener(keyListener);
                    DivFixedLengthInputMask divFixedLengthInputMask = (DivFixedLengthInputMask) divInputMaskBaseM126856b;
                    String str = (String) divFixedLengthInputMask.pattern.mo124184c(expressionResolver);
                    List<DivFixedLengthInputMask.PatternElement> list = divFixedLengthInputMask.patternElements;
                    ExpressionResolver expressionResolver2 = expressionResolver;
                    ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                    for (DivFixedLengthInputMask.PatternElement patternElement : list) {
                        char cX1 = StringsKt.m158079x1((CharSequence) patternElement.com.ironsource.v8.h.W java.lang.String.mo124184c(expressionResolver2));
                        Expression expression2 = patternElement.regex;
                        String str2 = expression2 != null ? (String) expression2.mo124184c(expressionResolver2) : null;
                        Character chY1 = StringsKt.m158080y1((CharSequence) patternElement.placeholder.mo124184c(expressionResolver2));
                        arrayList.add(new BaseInputMask.MaskKey(cX1, str2, chY1 != null ? chY1.charValue() : (char) 0));
                    }
                    BaseInputMask.MaskData maskData = new BaseInputMask.MaskData(str, arrayList, ((Boolean) divFixedLengthInputMask.alwaysVisible.mo124184c(expressionResolver)).booleanValue());
                    baseInputMask = (BaseInputMask) objectRef.f175969b;
                    if (baseInputMask != null) {
                        BaseInputMask.m120829z(baseInputMask, maskData, false, 2, null);
                        phoneInputMask = baseInputMask;
                    } else {
                        final Function2 function4 = function2;
                        phoneInputMask = new FixedLengthInputMask(maskData, new Function1<Exception, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeMask$updateMaskData$1.2
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121763b(Exception it) {
                                Intrinsics.m151744j(it, "it");
                                function4.invoke(it, new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder.observeMask.updateMaskData.1.2.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168497invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168497invoke() {
                                    }
                                });
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                m121763b((Exception) obj2);
                                return Unit.f175455a;
                            }
                        });
                    }
                } else if (divInputMaskBaseM126856b instanceof DivCurrencyInputMask) {
                    Expression expression3 = ((DivCurrencyInputMask) divInputMaskBaseM126856b).io.appmetrica.analytics.networktasks.internal.CommonUrlParts.LOCALE java.lang.String;
                    String str3 = expression3 != null ? (String) expression3.mo124184c(expressionResolver) : null;
                    if (str3 != null) {
                        locale = Locale.forLanguageTag(str3);
                        ErrorCollector errorCollector = errorCollectorM122383a;
                        String languageTag = locale.toLanguageTag();
                        if (!Intrinsics.m151739e(languageTag, str3)) {
                            errorCollector.m122381f(new IllegalArgumentException("Original locale tag '" + str3 + "' is not equals to final one '" + languageTag + '\''));
                        }
                    } else {
                        locale = Locale.getDefault();
                    }
                    divInputView.setKeyListener(DigitsKeyListener.getInstance("1234567890.,"));
                    Object obj2 = objectRef.f175969b;
                    BaseInputMask baseInputMask2 = (BaseInputMask) obj2;
                    if (baseInputMask2 != null) {
                        Intrinsics.m151742h(obj2, "null cannot be cast to non-null type com.yandex.div.core.util.mask.CurrencyInputMask");
                        Intrinsics.m151743i(locale, "locale");
                        ((CurrencyInputMask) obj2).m120869H(locale);
                        phoneInputMask = baseInputMask2;
                    } else {
                        Intrinsics.m151743i(locale, "locale");
                        final Function2 function5 = function2;
                        phoneInputMask = new CurrencyInputMask(locale, new Function1<Exception, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeMask$updateMaskData$1.4
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121764b(Exception it) {
                                Intrinsics.m151744j(it, "it");
                                function5.invoke(it, new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder.observeMask.updateMaskData.1.4.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168498invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168498invoke() {
                                    }
                                });
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                m121764b((Exception) obj3);
                                return Unit.f175455a;
                            }
                        });
                    }
                } else if (divInputMaskBaseM126856b instanceof DivPhoneInputMask) {
                    divInputView.setKeyListener(DigitsKeyListener.getInstance("1234567890"));
                    baseInputMask = (BaseInputMask) objectRef.f175969b;
                    if (baseInputMask != null) {
                        BaseInputMask.m120829z(baseInputMask, PhoneInputMaskKt.m120875b(), false, 2, null);
                        phoneInputMask = baseInputMask;
                    } else {
                        final Function2 function6 = function2;
                        phoneInputMask = new PhoneInputMask(new Function1<Exception, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeMask$updateMaskData$1.6
                            {
                                super(1);
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m121765b(Exception it) {
                                Intrinsics.m151744j(it, "it");
                                function6.invoke(it, new Function0<Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder.observeMask.updateMaskData.1.6.1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Object invoke() {
                                        m168499invoke();
                                        return Unit.f175455a;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                                    public final void m168499invoke() {
                                    }
                                });
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                                m121765b((Exception) obj3);
                                return Unit.f175455a;
                            }
                        });
                    }
                } else {
                    divInputView.setKeyListener(keyListener);
                }
                objectRef2.f175969b = phoneInputMask;
                function1.invoke(objectRef.f175969b);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121762b(obj);
                return Unit.f175455a;
            }
        };
        DivInputMask divInputMask = divInput.mask;
        DivInputMaskBase divInputMaskBaseM126856b = divInputMask != null ? divInputMask.m126856b() : null;
        if (divInputMaskBaseM126856b instanceof DivFixedLengthInputMask) {
            DivFixedLengthInputMask divFixedLengthInputMask = (DivFixedLengthInputMask) divInputMaskBaseM126856b;
            divInputView.mo120776c(divFixedLengthInputMask.pattern.mo124186f(expressionResolver, function3));
            for (DivFixedLengthInputMask.PatternElement patternElement : divFixedLengthInputMask.patternElements) {
                divInputView.mo120776c(patternElement.com.ironsource.v8.h.W java.lang.String.mo124186f(expressionResolver, function3));
                Expression expression2 = patternElement.regex;
                if (expression2 != null) {
                    divInputView.mo120776c(expression2.mo124186f(expressionResolver, function3));
                }
                divInputView.mo120776c(patternElement.placeholder.mo124186f(expressionResolver, function3));
            }
            divInputView.mo120776c(divFixedLengthInputMask.alwaysVisible.mo124186f(expressionResolver, function3));
        } else if ((divInputMaskBaseM126856b instanceof DivCurrencyInputMask) && (expression = ((DivCurrencyInputMask) divInputMaskBaseM126856b).io.appmetrica.analytics.networktasks.internal.CommonUrlParts.LOCALE java.lang.String) != null && (disposableMo124186f = expression.mo124186f(expressionResolver, function3)) != null) {
            divInputView.mo120776c(disposableMo124186f);
        }
        function3.invoke(Unit.f175455a);
    }

    /* JADX INFO: renamed from: x */
    private final void m121749x(final DivInputView divInputView, DivInput divInput, final ExpressionResolver expressionResolver) {
        final Expression expression = divInput.maxLength;
        if (expression == null) {
            return;
        }
        divInputView.mo120776c(expression.mo124187g(expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeMaxLength$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121766b(Object obj) {
                int i3;
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivInputView divInputView2 = divInputView;
                long jLongValue = ((Number) expression.mo124184c(expressionResolver)).longValue();
                long j3 = jLongValue >> 31;
                if (j3 == 0 || j3 == -1) {
                    i3 = (int) jLongValue;
                } else {
                    KAssert kAssert = KAssert.f135472a;
                    if (Assert.m123228q()) {
                        Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                    }
                    i3 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                divInputView2.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(i3)});
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121766b(obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: y */
    private final void m121750y(final DivInputView divInputView, DivInput divInput, final ExpressionResolver expressionResolver) {
        final Expression expression = divInput.maxVisibleLines;
        if (expression == null) {
            return;
        }
        divInputView.mo120776c(expression.mo124187g(expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeMaxVisibleLines$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121767b(Object obj) {
                int i3;
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                DivInputView divInputView2 = divInputView;
                long jLongValue = ((Number) expression.mo124184c(expressionResolver)).longValue();
                long j3 = jLongValue >> 31;
                if (j3 == 0 || j3 == -1) {
                    i3 = (int) jLongValue;
                } else {
                    KAssert kAssert = KAssert.f135472a;
                    if (Assert.m123228q()) {
                        Assert.m123222k("Unable convert '" + jLongValue + "' to Int");
                    }
                    i3 = jLongValue > 0 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                }
                divInputView2.setMaxLines(i3);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121767b(obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: z */
    private final void m121751z(final DivInputView divInputView, final DivInput divInput, final ExpressionResolver expressionResolver) {
        divInputView.mo120776c(divInput.selectAllOnFocus.mo124187g(expressionResolver, new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivInputBinder$observeSelectAllOnFocus$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121768b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                divInputView.setSelectAllOnFocus(((Boolean) divInput.selectAllOnFocus.mo124184c(expressionResolver)).booleanValue());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121768b(obj);
                return Unit.f175455a;
            }
        }));
    }

    /* JADX INFO: renamed from: n */
    public void m121752n(BindingContext context, DivInputView view, DivInput div, DivStatePath path) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        Intrinsics.m151744j(path, "path");
        DivInput div2 = view.getDiv();
        if (div == div2) {
            return;
        }
        ExpressionResolver expressionResolver = context.getExpressionResolver();
        this.baseBinder.m121553M(context, view, div, div2);
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
        view.setTextAlignment(5);
        AccessibilityStateProvider accessibilityStateProvider = this.accessibilityStateProvider;
        Context context2 = view.getContext();
        Intrinsics.m151743i(context2, "view.context");
        view.setAccessibilityEnabled$div_release(accessibilityStateProvider.m120716a(context2));
        m121740o(view, context, div, div2, expressionResolver);
        m121741p(view, div, expressionResolver);
        m121723D(view, div, expressionResolver);
        m121722C(view, div, expressionResolver);
        m121721B(view, div.textAlignmentHorizontal, div.textAlignmentVertical, expressionResolver);
        m121747v(view, div, expressionResolver);
        m121750y(view, div, expressionResolver);
        m121749x(view, div, expressionResolver);
        m121744s(view, div, expressionResolver);
        m121743r(view, div, expressionResolver);
        m121742q(view, div, expressionResolver);
        m121746u(view, div, expressionResolver);
        m121751z(view, div, expressionResolver);
        m121745t(view, div, expressionResolver);
        m121720A(view, div, expressionResolver, context.getDivView(), path);
        view.setFocusTracker$div_release(context.getDivView().getInputFocusTracker());
        InputFocusTracker focusTracker = view.getFocusTracker();
        if (focusTracker != null) {
            focusTracker.m122517e(view);
        }
    }
}
