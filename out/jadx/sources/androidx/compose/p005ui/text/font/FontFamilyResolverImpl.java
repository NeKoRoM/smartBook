package androidx.compose.p005ui.text.font;

import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0017\u0010\u0018J:\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R \u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010-\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006/"}, m150671d2 = {"Landroidx/compose/ui/text/font/FontFamilyResolverImpl;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "platformFontLoader", "Landroidx/compose/ui/text/font/PlatformResolveInterceptor;", "platformResolveInterceptor", "Landroidx/compose/ui/text/font/TypefaceRequestCache;", "typefaceRequestCache", "Landroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter;", "fontListFontFamilyTypefaceAdapter", "Landroidx/compose/ui/text/font/PlatformFontFamilyTypefaceAdapter;", "platformFamilyTypefaceAdapter", "<init>", "(Landroidx/compose/ui/text/font/PlatformFontLoader;Landroidx/compose/ui/text/font/PlatformResolveInterceptor;Landroidx/compose/ui/text/font/TypefaceRequestCache;Landroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter;Landroidx/compose/ui/text/font/PlatformFontFamilyTypefaceAdapter;)V", "Landroidx/compose/ui/text/font/TypefaceRequest;", "typefaceRequest", "Landroidx/compose/runtime/State;", "", "h", "(Landroidx/compose/ui/text/font/TypefaceRequest;)Landroidx/compose/runtime/State;", "Landroidx/compose/ui/text/font/FontFamily;", TtmlNode.ATTR_TTS_FONT_FAMILY, "", "g", "(Landroidx/compose/ui/text/font/FontFamily;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/text/font/FontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "Landroidx/compose/ui/text/font/FontStyle;", TtmlNode.ATTR_TTS_FONT_STYLE, "Landroidx/compose/ui/text/font/FontSynthesis;", "fontSynthesis", "a", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/FontWeight;II)Landroidx/compose/runtime/State;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "f", "()Landroidx/compose/ui/text/font/PlatformFontLoader;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/text/font/PlatformResolveInterceptor;", "c", "Landroidx/compose/ui/text/font/TypefaceRequestCache;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter;", "e", "Landroidx/compose/ui/text/font/PlatformFontFamilyTypefaceAdapter;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "createDefaultTypeface", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FontFamilyResolverImpl implements FontFamily.Resolver {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final PlatformFontLoader platformFontLoader;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PlatformResolveInterceptor platformResolveInterceptor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final TypefaceRequestCache typefaceRequestCache;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final PlatformFontFamilyTypefaceAdapter platformFamilyTypefaceAdapter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Function1 createDefaultTypeface;

    public FontFamilyResolverImpl(PlatformFontLoader platformFontLoader, PlatformResolveInterceptor platformResolveInterceptor, TypefaceRequestCache typefaceRequestCache, FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter, PlatformFontFamilyTypefaceAdapter platformFontFamilyTypefaceAdapter) {
        this.platformFontLoader = platformFontLoader;
        this.platformResolveInterceptor = platformResolveInterceptor;
        this.typefaceRequestCache = typefaceRequestCache;
        this.fontListFontFamilyTypefaceAdapter = fontListFontFamilyTypefaceAdapter;
        this.platformFamilyTypefaceAdapter = platformFontFamilyTypefaceAdapter;
        this.createDefaultTypeface = new Function1<TypefaceRequest, Object>() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$createDefaultTypeface$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(TypefaceRequest typefaceRequest) {
                return this.f30165g.m22803h(TypefaceRequest.m22916b(typefaceRequest, null, null, 0, 0, null, 30, null)).getValue();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FontFamilyResolverImpl(PlatformFontLoader platformFontLoader, PlatformResolveInterceptor platformResolveInterceptor, TypefaceRequestCache typefaceRequestCache, FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter, PlatformFontFamilyTypefaceAdapter platformFontFamilyTypefaceAdapter, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(platformFontLoader, (i3 & 2) != 0 ? PlatformResolveInterceptor.INSTANCE.m22895a() : platformResolveInterceptor, (i3 & 4) != 0 ? FontFamilyResolverKt.m22812b() : typefaceRequestCache, (i3 & 8) != 0 ? new FontListFontFamilyTypefaceAdapter(FontFamilyResolverKt.m22811a(), null, 2, 0 == true ? 1 : 0) : fontListFontFamilyTypefaceAdapter, (i3 & 16) != 0 ? new PlatformFontFamilyTypefaceAdapter() : platformFontFamilyTypefaceAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final State m22803h(final TypefaceRequest typefaceRequest) {
        return this.typefaceRequestCache.m22925d(typefaceRequest, new Function1<Function1<? super TypefaceResult, ? extends Unit>, TypefaceResult>() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$resolve$result$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TypefaceResult invoke(Function1 function1) {
                TypefaceResult typefaceResultM22823c = this.f30174g.fontListFontFamilyTypefaceAdapter.m22823c(typefaceRequest, this.f30174g.getPlatformFontLoader(), function1, this.f30174g.createDefaultTypeface);
                if (typefaceResultM22823c == null && (typefaceResultM22823c = this.f30174g.platformFamilyTypefaceAdapter.m22894a(typefaceRequest, this.f30174g.getPlatformFontLoader(), function1, this.f30174g.createDefaultTypeface)) == null) {
                    throw new IllegalStateException("Could not load font");
                }
                return typefaceResultM22823c;
            }
        });
    }

    @Override // androidx.compose.ui.text.font.FontFamily.Resolver
    /* JADX INFO: renamed from: a */
    public State mo22797a(FontFamily fontFamily, FontWeight fontWeight, int fontStyle, int fontSynthesis) {
        return m22803h(new TypefaceRequest(this.platformResolveInterceptor.mo22752a(fontFamily), this.platformResolveInterceptor.mo22753b(fontWeight), this.platformResolveInterceptor.mo22754c(fontStyle), this.platformResolveInterceptor.mo22755d(fontSynthesis), this.platformFontLoader.getCacheKey(), null));
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final PlatformFontLoader getPlatformFontLoader() {
        return this.platformFontLoader;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public Object m22805g(FontFamily fontFamily, Continuation continuation) {
        FontFamilyResolverImpl$preload$1 fontFamilyResolverImpl$preload$1;
        final FontFamilyResolverImpl fontFamilyResolverImpl;
        if (continuation instanceof FontFamilyResolverImpl$preload$1) {
            fontFamilyResolverImpl$preload$1 = (FontFamilyResolverImpl$preload$1) continuation;
            int i3 = fontFamilyResolverImpl$preload$1.f30170p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fontFamilyResolverImpl$preload$1.f30170p = i3 - Integer.MIN_VALUE;
            } else {
                fontFamilyResolverImpl$preload$1 = new FontFamilyResolverImpl$preload$1(this, continuation);
            }
        } else {
            fontFamilyResolverImpl$preload$1 = new FontFamilyResolverImpl$preload$1(this, continuation);
        }
        Object obj = fontFamilyResolverImpl$preload$1.f30168n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = fontFamilyResolverImpl$preload$1.f30170p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (!(fontFamily instanceof FontListFontFamily)) {
                return Unit.f175455a;
            }
            FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter = this.fontListFontFamilyTypefaceAdapter;
            PlatformFontLoader platformFontLoader = this.platformFontLoader;
            fontFamilyResolverImpl$preload$1.f30166l = this;
            fontFamilyResolverImpl$preload$1.f30167m = fontFamily;
            fontFamilyResolverImpl$preload$1.f30170p = 1;
            if (fontListFontFamilyTypefaceAdapter.m22822b(fontFamily, platformFontLoader, fontFamilyResolverImpl$preload$1) == objF) {
                return objF;
            }
            fontFamilyResolverImpl = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fontFamily = (FontFamily) fontFamilyResolverImpl$preload$1.f30167m;
            fontFamilyResolverImpl = (FontFamilyResolverImpl) fontFamilyResolverImpl$preload$1.f30166l;
            ResultKt.m150695b(obj);
        }
        List fonts = ((FontListFontFamily) fontFamily).getFonts();
        ArrayList arrayList = new ArrayList(fonts.size());
        int size = fonts.size();
        for (int i5 = 0; i5 < size; i5++) {
            Font font = (Font) fonts.get(i5);
            arrayList.add(new TypefaceRequest(fontFamilyResolverImpl.platformResolveInterceptor.mo22752a(fontFamily), fontFamilyResolverImpl.platformResolveInterceptor.mo22753b(font.getWeight()), fontFamilyResolverImpl.platformResolveInterceptor.mo22754c(font.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_STYLE java.lang.String()), FontSynthesis.INSTANCE.m22864a(), fontFamilyResolverImpl.platformFontLoader.getCacheKey(), null));
        }
        fontFamilyResolverImpl.typefaceRequestCache.m22924c(arrayList, new Function1<TypefaceRequest, TypefaceResult>() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final TypefaceResult invoke(TypefaceRequest typefaceRequest) {
                TypefaceResult typefaceResultM22823c = this.f30171g.fontListFontFamilyTypefaceAdapter.m22823c(typefaceRequest, this.f30171g.getPlatformFontLoader(), new Function1<TypefaceResult.Immutable, Unit>() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$2.1
                    /* JADX INFO: renamed from: b */
                    public final void m22808b(TypefaceResult.Immutable immutable) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m22808b((TypefaceResult.Immutable) obj2);
                        return Unit.f175455a;
                    }
                }, this.f30171g.createDefaultTypeface);
                if (typefaceResultM22823c == null && (typefaceResultM22823c = this.f30171g.platformFamilyTypefaceAdapter.m22894a(typefaceRequest, this.f30171g.getPlatformFontLoader(), new Function1<TypefaceResult.Immutable, Unit>() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$preload$2.2
                    /* JADX INFO: renamed from: b */
                    public final void m22809b(TypefaceResult.Immutable immutable) {
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                        m22809b((TypefaceResult.Immutable) obj2);
                        return Unit.f175455a;
                    }
                }, this.f30171g.createDefaultTypeface)) == null) {
                    throw new IllegalStateException("Could not load font");
                }
                return typefaceResultM22823c;
            }
        });
        return Unit.f175455a;
    }
}
