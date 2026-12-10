package androidx.compose.foundation.text;

import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.HoverableKt;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.draw.ClipKt;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.OffsetKt;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.Outline;
import androidx.compose.p005ui.graphics.Path;
import androidx.compose.p005ui.graphics.Shape;
import androidx.compose.p005ui.input.pointer.PointerIcon;
import androidx.compose.p005ui.input.pointer.PointerIconKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.platform.UriHandler;
import androidx.compose.p005ui.text.AnnotatedString;
import androidx.compose.p005ui.text.LinkAnnotation;
import androidx.compose.p005ui.text.LinkInteractionListener;
import androidx.compose.p005ui.text.SpanStyle;
import androidx.compose.p005ui.text.TextLayoutInput;
import androidx.compose.p005ui.text.TextLayoutResult;
import androidx.compose.p005ui.text.TextLinkStyles;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntRect;
import androidx.compose.p005ui.unit.IntRectKt;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import com.json.C13832nb;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u0004\u0018\u00010\u0016*\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ@\u0010&\u001a\u00020\u001d2\u0016\u0010!\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010 \"\u0004\u0018\u00010\u00012\u0017\u0010%\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001d0\"¢\u0006\u0002\b$H\u0003¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u001dH\u0007¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0002H\u0000¢\u0006\u0004\b*\u0010+R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010+R/\u00106\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u00010/8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b(\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010:\u001a\u00020\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u0010-\u001a\u0004\b8\u0010+\"\u0004\b9\u0010\u0005R+\u0010>\u001a\u0019\u0012\u0015\u0012\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001d0\"¢\u0006\u0002\b$0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0017\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8F¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006G²\u0006\f\u0010D\u001a\u00020@8\nX\u008a\u0084\u0002²\u0006\f\u0010E\u001a\u00020@8\nX\u008a\u0084\u0002²\u0006\f\u0010F\u001a\u00020@8\nX\u008a\u0084\u0002"}, m150671d2 = {"Landroidx/compose/foundation/text/TextLinkScope;", "", "Landroidx/compose/ui/text/AnnotatedString;", "initialText", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;)V", "Landroidx/compose/ui/Modifier;", "", "start", TtmlNode.END, "w", "(Landroidx/compose/ui/Modifier;II)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/LinkAnnotation;", "Landroidx/compose/foundation/text/LinkRange;", "range", "Landroidx/compose/ui/graphics/Shape;", "v", "(Landroidx/compose/ui/text/AnnotatedString$Range;)Landroidx/compose/ui/graphics/Shape;", "Landroidx/compose/ui/graphics/Path;", "t", "(Landroidx/compose/ui/text/AnnotatedString$Range;)Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/text/SpanStyle;", "other", "s", "(Landroidx/compose/ui/text/SpanStyle;Landroidx/compose/ui/text/SpanStyle;)Landroidx/compose/ui/text/SpanStyle;", "link", "Landroidx/compose/ui/platform/UriHandler;", "uriHandler", "", "r", "(Landroidx/compose/ui/text/LinkAnnotation;Landroidx/compose/ui/platform/UriHandler;)V", "", "keys", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/TextAnnotatorScope;", "Lkotlin/ExtensionFunctionType;", "block", "f", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/Composer;I)V", C13832nb.f102296q, "()Landroidx/compose/ui/text/AnnotatedString;", "a", "Landroidx/compose/ui/text/AnnotatedString;", "getInitialText$foundation_release", "Landroidx/compose/ui/text/TextLayoutResult;", "<set-?>", "Landroidx/compose/runtime/MutableState;", CampaignEx.JSON_KEY_AD_Q, "()Landroidx/compose/ui/text/TextLayoutResult;", "u", "(Landroidx/compose/ui/text/TextLayoutResult;)V", "textLayoutResult", "c", TtmlNode.TAG_P, "setText$foundation_release", "text", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "annotators", "Lkotlin/Function0;", "", "o", "()Lkotlin/jvm/functions/Function0;", "shouldMeasureLinks", "isHovered", "isFocused", "isPressed", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TextLinkScope {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AnnotatedString initialText;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableState textLayoutResult = SnapshotStateKt__SnapshotStateKt.m15856e(null, null, 2, null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private AnnotatedString text;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SnapshotStateList annotators;

    public TextLinkScope(AnnotatedString annotatedString) {
        SpanStyle style;
        this.initialText = annotatedString;
        AnnotatedString.Builder builder = new AnnotatedString.Builder(annotatedString);
        List listM21992d = annotatedString.m21992d(0, annotatedString.length());
        int size = listM21992d.size();
        for (int i3 = 0; i3 < size; i3++) {
            AnnotatedString.Range range = (AnnotatedString.Range) listM21992d.get(i3);
            TextLinkStyles styles = ((LinkAnnotation) range.m22021e()).getStyles();
            if (styles != null && (style = styles.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String()) != null) {
                builder.m22008b(style, range.m22022f(), range.m22020d());
            }
        }
        this.text = builder.m22015i();
        this.annotators = SnapshotStateKt.m15823f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final boolean m7355c(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m7356d(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final boolean m7357e(State state) {
        return ((Boolean) state.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m7358f(final Object[] objArr, final Function1 function1, Composer composer, final int i3) {
        Composer composerMo14944y = composer.mo14944y(-2083052099);
        int i4 = (i3 & 48) == 0 ? (composerMo14944y.mo14911N(function1) ? 32 : 16) | i3 : i3;
        if ((i3 & 384) == 0) {
            i4 |= composerMo14944y.mo14911N(this) ? 256 : 128;
        }
        composerMo14944y.mo14913P(-416717687, Integer.valueOf(objArr.length));
        for (Object obj : objArr) {
            i4 |= composerMo14944y.mo14911N(obj) ? 4 : 0;
        }
        composerMo14944y.mo14918U();
        if ((i4 & 14) == 0) {
            i4 |= 2;
        }
        if ((i4 & 147) == 146 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-2083052099, i4, -1, "androidx.compose.foundation.text.TextLinkScope.StyleAnnotation (TextLinkScope.kt:237)");
            }
            SpreadBuilder spreadBuilder = new SpreadBuilder(2);
            spreadBuilder.m151793a(function1);
            spreadBuilder.m151794b(objArr);
            Object[] objArrM151796d = spreadBuilder.m151796d(new Object[spreadBuilder.m151795c()]);
            boolean zMo14911N = ((i4 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) == 32) | composerMo14944y.mo14911N(this);
            Object objMo14909L = composerMo14944y.mo14909L();
            if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
                objMo14909L = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.text.TextLinkScope$StyleAnnotation$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                        this.f10487g.annotators.add(function1);
                        final TextLinkScope textLinkScope = this.f10487g;
                        final Function1 function2 = function1;
                        return new DisposableEffectResult() { // from class: androidx.compose.foundation.text.TextLinkScope$StyleAnnotation$1$1$invoke$$inlined$onDispose$1
                            @Override // androidx.compose.runtime.DisposableEffectResult
                            public void dispose() {
                                textLinkScope.annotators.remove(function2);
                            }
                        };
                    }
                };
                composerMo14944y.mo14902E(objMo14909L);
            }
            EffectsKt.m15218c(objArrM151796d, (Function1) objMo14909L, composerMo14944y, 0);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.TextLinkScope$StyleAnnotation$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m7381b(Composer composer2, int i5) {
                    TextLinkScope textLinkScope = this.f10491g;
                    Object[] objArr2 = objArr;
                    textLinkScope.m7358f(Arrays.copyOf(objArr2, objArr2.length), function1, composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj2, Object obj3) {
                    m7381b((Composer) obj2, ((Number) obj3).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final void m7366r(LinkAnnotation link, UriHandler uriHandler) {
        LinkInteractionListener linkInteractionListener;
        Unit unit;
        if (!(link instanceof LinkAnnotation.Url)) {
            if (!(link instanceof LinkAnnotation.Clickable) || (linkInteractionListener = link.getLinkInteractionListener()) == null) {
                return;
            }
            linkInteractionListener.m22065a(link);
            return;
        }
        LinkInteractionListener linkInteractionListener2 = link.getLinkInteractionListener();
        if (linkInteractionListener2 != null) {
            linkInteractionListener2.m22065a(link);
            unit = Unit.f175455a;
        } else {
            unit = null;
        }
        if (unit == null) {
            try {
                uriHandler.mo21129a(((LinkAnnotation.Url) link).getUrl());
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final SpanStyle m7367s(SpanStyle spanStyle, SpanStyle spanStyle2) {
        SpanStyle spanStyleM22295y;
        return (spanStyle == null || (spanStyleM22295y = spanStyle.m22295y(spanStyle2)) == null) ? spanStyle2 : spanStyleM22295y;
    }

    /* JADX INFO: renamed from: t */
    private final Path m7368t(AnnotatedString.Range range) {
        TextLayoutResult textLayoutResultM7376q;
        if (!((Boolean) m7374o().invoke()).booleanValue() || (textLayoutResultM7376q = m7376q()) == null) {
            return null;
        }
        Path pathM22372z = textLayoutResultM7376q.m22372z(range.m22022f(), range.m22020d());
        Rect rectM22351d = textLayoutResultM7376q.m22351d(range.m22022f());
        pathM22372z.mo17662g(Offset.m17470u(OffsetKt.m17475a(textLayoutResultM7376q.m22363q(range.m22022f()) == textLayoutResultM7376q.m22363q(range.m22020d()) ? Math.min(textLayoutResultM7376q.m22351d(range.m22020d() - 1).m17496o(), rectM22351d.m17496o()) : 0.0f, rectM22351d.m17499r())));
        return pathM22372z;
    }

    /* JADX INFO: renamed from: v */
    private final Shape m7369v(AnnotatedString.Range range) {
        final Path pathM7368t = m7368t(range);
        if (pathM7368t != null) {
            return new Shape() { // from class: androidx.compose.foundation.text.TextLinkScope$shapeForRange$1$1
                @Override // androidx.compose.p005ui.graphics.Shape
                /* JADX INFO: renamed from: a */
                public Outline mo3980a(long size, LayoutDirection layoutDirection, Density density) {
                    return new Outline.Generic(pathM7368t);
                }
            };
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    private final Modifier m7370w(Modifier modifier, final int i3, final int i4) {
        return modifier.mo2732j0(new TextRangeLayoutModifier(new TextRangeScopeMeasurePolicy() { // from class: androidx.compose.foundation.text.c
            @Override // androidx.compose.foundation.text.TextRangeScopeMeasurePolicy
            /* JADX INFO: renamed from: a */
            public final TextRangeLayoutMeasureResult mo7392a(TextRangeLayoutMeasureScope textRangeLayoutMeasureScope) {
                return TextLinkScope.m7371x(this.f10531a, i3, i4, textRangeLayoutMeasureScope);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final TextRangeLayoutMeasureResult m7371x(TextLinkScope textLinkScope, int i3, int i4, TextRangeLayoutMeasureScope textRangeLayoutMeasureScope) {
        TextLayoutResult textLayoutResultM7376q = textLinkScope.m7376q();
        if (textLayoutResultM7376q == null) {
            return textRangeLayoutMeasureScope.m7389a(0, 0, new Function0<IntOffset>() { // from class: androidx.compose.foundation.text.TextLinkScope$textRange$1$layoutResult$1
                /* JADX INFO: renamed from: b */
                public final long m7383b() {
                    return IntOffset.INSTANCE.m23609a();
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    return IntOffset.m23595b(m7383b());
                }
            });
        }
        final IntRect intRectM23630b = IntRectKt.m23630b(textLayoutResultM7376q.m22372z(i3, i4).getBounds());
        return textRangeLayoutMeasureScope.m7389a(intRectM23630b.m23625l(), intRectM23630b.m23619f(), new Function0<IntOffset>() { // from class: androidx.compose.foundation.text.TextLinkScope$textRange$1$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: b */
            public final long m7382b() {
                return intRectM23630b.m23624k();
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                return IntOffset.m23595b(m7382b());
            }
        });
    }

    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX INFO: renamed from: b */
    public final void m7372b(Composer composer, final int i3) {
        int i4;
        Modifier modifierM17131a;
        ?? r9 = 0;
        Composer composerMo14944y = composer.mo14944y(1154651354);
        int i5 = 6;
        if ((i3 & 6) == 0) {
            i4 = (composerMo14944y.mo14911N(this) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i4 & 3) == 2 && composerMo14944y.mo14921b()) {
            composerMo14944y.mo14930k();
        } else {
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1154651354, i4, -1, "androidx.compose.foundation.text.TextLinkScope.LinksComposables (TextLinkScope.kt:152)");
            }
            final UriHandler uriHandler = (UriHandler) composerMo14944y.mo14900C(CompositionLocalsKt.m21171q());
            AnnotatedString annotatedString = this.text;
            List listM21992d = annotatedString.m21992d(0, annotatedString.length());
            int size = listM21992d.size();
            int i6 = 0;
            while (i6 < size) {
                final AnnotatedString.Range range = (AnnotatedString.Range) listM21992d.get(i6);
                Shape shapeM7369v = m7369v(range);
                if (shapeM7369v == null || (modifierM17131a = ClipKt.m17131a(Modifier.INSTANCE, shapeM7369v)) == null) {
                    modifierM17131a = Modifier.INSTANCE;
                }
                Object objMo14909L = composerMo14944y.mo14909L();
                Composer.Companion companion = Composer.INSTANCE;
                if (objMo14909L == companion.m14946a()) {
                    objMo14909L = InteractionSourceKt.m4968a();
                    composerMo14944y.mo14902E(objMo14909L);
                }
                MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objMo14909L;
                Modifier modifierM19381b = PointerIconKt.m19381b(HoverableKt.m4084b(m7370w(modifierM17131a, range.m22022f(), range.m22020d()), mutableInteractionSource, r9, 2, null), PointerIcon.INSTANCE.m19379b(), r9, 2, null);
                boolean zMo14911N = composerMo14944y.mo14911N(this) | composerMo14944y.mo14935p(range) | composerMo14944y.mo14911N(uriHandler);
                Object objMo14909L2 = composerMo14944y.mo14909L();
                if (zMo14911N || objMo14909L2 == companion.m14946a()) {
                    objMo14909L2 = new Function0<Unit>() { // from class: androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m168140invoke();
                            return Unit.f175455a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m168140invoke() {
                            this.f10477g.m7366r((LinkAnnotation) range.m22021e(), uriHandler);
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L2);
                }
                BoxKt.m5073a(ClickableKt.m3949e(modifierM19381b, mutableInteractionSource, null, (252 & 4) != 0, (252 & 8) != 0 ? null : null, (252 & 16) != 0 ? null : null, (252 & 32) != 0 ? null : null, (252 & 64) != 0 ? null : null, (252 & 128) != 0 ? null : null, (Function0) objMo14909L2), composerMo14944y, r9);
                final State stateM4965a = HoverInteractionKt.m4965a(mutableInteractionSource, composerMo14944y, i5);
                final State stateM4962a = FocusInteractionKt.m4962a(mutableInteractionSource, composerMo14944y, i5);
                final State stateM4975a = PressInteractionKt.m4975a(mutableInteractionSource, composerMo14944y, i5);
                Object objValueOf = Boolean.valueOf(m7357e(stateM4965a));
                Object objValueOf2 = Boolean.valueOf(m7355c(stateM4962a));
                Object objValueOf3 = Boolean.valueOf(m7356d(stateM4975a));
                TextLinkStyles styles = ((LinkAnnotation) range.m22021e()).getStyles();
                Object style = styles != null ? styles.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String() : null;
                TextLinkStyles styles2 = ((LinkAnnotation) range.m22021e()).getStyles();
                Object focusedStyle = styles2 != null ? styles2.getFocusedStyle() : null;
                TextLinkStyles styles3 = ((LinkAnnotation) range.m22021e()).getStyles();
                Object hoveredStyle = styles3 != null ? styles3.getHoveredStyle() : null;
                TextLinkStyles styles4 = ((LinkAnnotation) range.m22021e()).getStyles();
                Object pressedStyle = styles4 != null ? styles4.getPressedStyle() : null;
                Object[] objArr = new Object[7];
                objArr[r9] = objValueOf;
                objArr[1] = objValueOf2;
                objArr[2] = objValueOf3;
                objArr[3] = style;
                objArr[4] = focusedStyle;
                objArr[5] = hoveredStyle;
                objArr[6] = pressedStyle;
                boolean zMo14911N2 = composerMo14944y.mo14911N(this) | composerMo14944y.mo14935p(range) | composerMo14944y.mo14935p(stateM4962a) | composerMo14944y.mo14935p(stateM4965a) | composerMo14944y.mo14935p(stateM4975a);
                Object objMo14909L3 = composerMo14944y.mo14909L();
                if (zMo14911N2 || objMo14909L3 == companion.m14946a()) {
                    objMo14909L3 = new Function1<TextAnnotatorScope, Unit>() { // from class: androidx.compose.foundation.text.TextLinkScope$LinksComposables$1$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m7378b(TextAnnotatorScope textAnnotatorScope) {
                            TextLinkStyles styles5;
                            TextLinkStyles styles6;
                            TextLinkStyles styles7;
                            TextLinkScope textLinkScope = this.f10480g;
                            TextLinkStyles styles8 = ((LinkAnnotation) range.m22021e()).getStyles();
                            SpanStyle pressedStyle2 = null;
                            SpanStyle spanStyleM7367s = textLinkScope.m7367s(textLinkScope.m7367s(styles8 != null ? styles8.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String() : null, (!TextLinkScope.m7355c(stateM4962a) || (styles7 = ((LinkAnnotation) range.m22021e()).getStyles()) == null) ? null : styles7.getFocusedStyle()), (!TextLinkScope.m7357e(stateM4965a) || (styles6 = ((LinkAnnotation) range.m22021e()).getStyles()) == null) ? null : styles6.getHoveredStyle());
                            if (TextLinkScope.m7356d(stateM4975a) && (styles5 = ((LinkAnnotation) range.m22021e()).getStyles()) != null) {
                                pressedStyle2 = styles5.getPressedStyle();
                            }
                            SpanStyle spanStyleM7367s2 = textLinkScope.m7367s(spanStyleM7367s, pressedStyle2);
                            if (spanStyleM7367s2 != null) {
                                AnnotatedString.Range range2 = range;
                                textAnnotatorScope.m7228a(spanStyleM7367s2, range2.m22022f(), range2.m22020d());
                            }
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            m7378b((TextAnnotatorScope) obj);
                            return Unit.f175455a;
                        }
                    };
                    composerMo14944y.mo14902E(objMo14909L3);
                }
                m7358f(objArr, (Function1) objMo14909L3, composerMo14944y, (i4 << 6) & 896);
                i6++;
                listM21992d = listM21992d;
                uriHandler = uriHandler;
                size = size;
                r9 = 0;
                i5 = 6;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }
        ScopeUpdateScope scopeUpdateScopeMo14898A = composerMo14944y.mo14898A();
        if (scopeUpdateScopeMo14898A != null) {
            scopeUpdateScopeMo14898A.mo15409a(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.TextLinkScope$LinksComposables$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                /* JADX INFO: renamed from: b */
                public final void m7379b(Composer composer2, int i7) {
                    this.f10485g.m7372b(composer2, RecomposeScopeImplKt.m15433a(i3 | 1));
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    m7379b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.f175455a;
                }
            });
        }
    }

    /* JADX INFO: renamed from: n */
    public final AnnotatedString m7373n() {
        AnnotatedString annotatedStringM22015i;
        if (this.annotators.isEmpty()) {
            annotatedStringM22015i = this.text;
        } else {
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            builder.m22012f(this.initialText);
            TextAnnotatorScope textAnnotatorScope = new TextAnnotatorScope(builder);
            SnapshotStateList snapshotStateList = this.annotators;
            int size = snapshotStateList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((Function1) snapshotStateList.get(i3)).invoke(textAnnotatorScope);
            }
            annotatedStringM22015i = builder.m22015i();
        }
        this.text = annotatedStringM22015i;
        return annotatedStringM22015i;
    }

    /* JADX INFO: renamed from: o */
    public final Function0 m7374o() {
        return new Function0<Boolean>() { // from class: androidx.compose.foundation.text.TextLinkScope$shouldMeasureLinks$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                TextLayoutInput layoutInput;
                AnnotatedString text = this.f10496g.getText();
                TextLayoutResult textLayoutResultM7376q = this.f10496g.m7376q();
                return Boolean.valueOf(Intrinsics.m151739e(text, (textLayoutResultM7376q == null || (layoutInput = textLayoutResultM7376q.getLayoutInput()) == null) ? null : layoutInput.getText()));
            }
        };
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final AnnotatedString getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: q */
    public final TextLayoutResult m7376q() {
        return (TextLayoutResult) this.textLayoutResult.getValue();
    }

    /* JADX INFO: renamed from: u */
    public final void m7377u(TextLayoutResult textLayoutResult) {
        this.textLayoutResult.setValue(textLayoutResult);
    }
}
