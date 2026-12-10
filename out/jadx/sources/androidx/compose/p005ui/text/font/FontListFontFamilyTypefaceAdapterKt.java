package androidx.compose.p005ui.text.font;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u0012\u0004\u0012\u00020\t0\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"", "Landroidx/compose/ui/text/font/Font;", "Landroidx/compose/ui/text/font/TypefaceRequest;", "typefaceRequest", "Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "asyncTypefaceCache", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "platformFontLoader", "Lkotlin/Function1;", "", "createDefaultTypeface", "Lkotlin/Pair;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;Landroidx/compose/ui/text/font/TypefaceRequest;Landroidx/compose/ui/text/font/AsyncTypefaceCache;Landroidx/compose/ui/text/font/PlatformFontLoader;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;", "ui-text_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FontListFontFamilyTypefaceAdapterKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final Pair m22826b(List list, TypefaceRequest typefaceRequest, AsyncTypefaceCache asyncTypefaceCache, PlatformFontLoader platformFontLoader, Function1 function1) {
        Object objMo22746c;
        Object objM150685b;
        int size = list.size();
        List listT = null;
        for (int i3 = 0; i3 < size; i3++) {
            Font font = (Font) list.get(i3);
            int loadingStrategy = font.getLoadingStrategy();
            FontLoadingStrategy.Companion companion = FontLoadingStrategy.INSTANCE;
            if (FontLoadingStrategy.m22832f(loadingStrategy, companion.m22837b())) {
                synchronized (asyncTypefaceCache.cacheLock) {
                    try {
                        AsyncTypefaceCache.Key key = new AsyncTypefaceCache.Key(font, platformFontLoader.getCacheKey());
                        AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.resultCache.m22723d(key);
                        if (asyncTypefaceResult == null) {
                            asyncTypefaceResult = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.permanentCache.m22730b(key);
                        }
                        if (asyncTypefaceResult != null) {
                            objMo22746c = asyncTypefaceResult.getResult();
                        } else {
                            Unit unit = Unit.f175455a;
                            try {
                                objMo22746c = platformFontLoader.mo22746c(font);
                                AsyncTypefaceCache.m22770f(asyncTypefaceCache, font, platformFontLoader, objMo22746c, false, 8, null);
                            } catch (Exception e3) {
                                throw new IllegalStateException("Unable to load font " + font, e3);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (objMo22746c != null) {
                    return TuplesKt.m150704a(listT, FontSynthesis_androidKt.m22868a(typefaceRequest.getFontSynthesis(), objMo22746c, font, typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()));
                }
                throw new IllegalStateException("Unable to load font " + font);
            }
            if (FontLoadingStrategy.m22832f(loadingStrategy, companion.m22838c())) {
                synchronized (asyncTypefaceCache.cacheLock) {
                    try {
                        AsyncTypefaceCache.Key key2 = new AsyncTypefaceCache.Key(font, platformFontLoader.getCacheKey());
                        AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult2 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.resultCache.m22723d(key2);
                        if (asyncTypefaceResult2 == null) {
                            asyncTypefaceResult2 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.permanentCache.m22730b(key2);
                        }
                        if (asyncTypefaceResult2 != null) {
                            objM150685b = asyncTypefaceResult2.getResult();
                        } else {
                            Unit unit2 = Unit.f175455a;
                            try {
                                Result.Companion companion2 = Result.INSTANCE;
                                objM150685b = Result.m150685b(platformFontLoader.mo22746c(font));
                            } catch (Throwable th2) {
                                Result.Companion companion3 = Result.INSTANCE;
                                objM150685b = Result.m150685b(ResultKt.m150694a(th2));
                            }
                            if (Result.m150690g(objM150685b)) {
                                objM150685b = null;
                            }
                            AsyncTypefaceCache.m22770f(asyncTypefaceCache, font, platformFontLoader, objM150685b, false, 8, null);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                if (objM150685b != null) {
                    return TuplesKt.m150704a(listT, FontSynthesis_androidKt.m22868a(typefaceRequest.getFontSynthesis(), objM150685b, font, typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()));
                }
            } else {
                if (!FontLoadingStrategy.m22832f(loadingStrategy, companion.m22836a())) {
                    throw new IllegalStateException("Unknown font type " + font);
                }
                AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResultM22771d = asyncTypefaceCache.m22771d(font, platformFontLoader);
                if (asyncTypefaceResultM22771d != null) {
                    if (!AsyncTypefaceCache.AsyncTypefaceResult.m22778e(asyncTypefaceResultM22771d.getResult()) && asyncTypefaceResultM22771d.getResult() != null) {
                        return TuplesKt.m150704a(listT, FontSynthesis_androidKt.m22868a(typefaceRequest.getFontSynthesis(), asyncTypefaceResultM22771d.getResult(), font, typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()));
                    }
                } else if (listT == null) {
                    listT = CollectionsKt.m151048t(font);
                } else {
                    listT.add(font);
                }
            }
        }
        return TuplesKt.m150704a(listT, function1.invoke(typefaceRequest));
    }
}
