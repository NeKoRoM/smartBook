package androidx.compose.p005ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0003\u001a\n \r*\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0011\u001a\u0004\b\u000e\u0010\u0012¨\u0006\u0014"}, m150671d2 = {"Landroidx/compose/ui/text/font/AndroidFontLoader;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/compose/ui/text/font/Font;", "font", "Landroid/graphics/Typeface;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/text/font/Font;)Landroid/graphics/Typeface;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/text/font/Font;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin.jvm.PlatformType", "a", "Landroid/content/Context;", "", "Ljava/lang/Object;", "()Ljava/lang/Object;", "cacheKey", "ui-text_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidFontLoader implements PlatformFontLoader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Object cacheKey;

    public AndroidFontLoader(Context context) {
        this.context = context.getApplicationContext();
    }

    @Override // androidx.compose.p005ui.text.font.PlatformFontLoader
    /* JADX INFO: renamed from: a, reason: from getter */
    public Object getCacheKey() {
        return this.cacheKey;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.text.font.PlatformFontLoader
    /* JADX INFO: renamed from: b */
    public Object mo22745b(Font font, Continuation continuation) {
        AndroidFontLoader$awaitLoad$1 androidFontLoader$awaitLoad$1;
        AndroidFontLoader androidFontLoader;
        if (continuation instanceof AndroidFontLoader$awaitLoad$1) {
            androidFontLoader$awaitLoad$1 = (AndroidFontLoader$awaitLoad$1) continuation;
            int i3 = androidFontLoader$awaitLoad$1.f30095p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                androidFontLoader$awaitLoad$1.f30095p = i3 - Integer.MIN_VALUE;
            } else {
                androidFontLoader$awaitLoad$1 = new AndroidFontLoader$awaitLoad$1(this, continuation);
            }
        } else {
            androidFontLoader$awaitLoad$1 = new AndroidFontLoader$awaitLoad$1(this, continuation);
        }
        Object objM22751d = androidFontLoader$awaitLoad$1.f30093n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = androidFontLoader$awaitLoad$1.f30095p;
        if (i4 != 0) {
            if (i4 == 1) {
                ResultKt.m150695b(objM22751d);
            }
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            font = (Font) androidFontLoader$awaitLoad$1.f30092m;
            androidFontLoader = (AndroidFontLoader) androidFontLoader$awaitLoad$1.f30091l;
            ResultKt.m150695b(objM22751d);
            return PlatformTypefaces_androidKt.m22905c((Typeface) objM22751d, ((ResourceFont) font).getVariationSettings(), androidFontLoader.context);
        }
        ResultKt.m150695b(objM22751d);
        if (font instanceof AndroidFont) {
            AndroidFont androidFont = (AndroidFont) font;
            AndroidFont.TypefaceLoader typefaceLoader = androidFont.getTypefaceLoader();
            Context context = this.context;
            androidFontLoader$awaitLoad$1.f30095p = 1;
            objM22751d = typefaceLoader.mo22743b(context, androidFont, androidFontLoader$awaitLoad$1);
            return objM22751d == objF ? objF : objM22751d;
        }
        if (!(font instanceof ResourceFont)) {
            throw new IllegalArgumentException("Unknown font type: " + font);
        }
        Context context2 = this.context;
        androidFontLoader$awaitLoad$1.f30091l = this;
        androidFontLoader$awaitLoad$1.f30092m = font;
        androidFontLoader$awaitLoad$1.f30095p = 2;
        objM22751d = AndroidFontLoader_androidKt.m22751d((ResourceFont) font, context2, androidFontLoader$awaitLoad$1);
        if (objM22751d == objF) {
            return objF;
        }
        androidFontLoader = this;
        return PlatformTypefaces_androidKt.m22905c((Typeface) objM22751d, ((ResourceFont) font).getVariationSettings(), androidFontLoader.context);
    }

    @Override // androidx.compose.p005ui.text.font.PlatformFontLoader
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Typeface mo22746c(Font font) {
        Object objM150685b;
        Typeface typefaceM22750c;
        if (font instanceof AndroidFont) {
            AndroidFont androidFont = (AndroidFont) font;
            return androidFont.getTypefaceLoader().mo22742a(this.context, androidFont);
        }
        if (!(font instanceof ResourceFont)) {
            return null;
        }
        int loadingStrategy = font.getLoadingStrategy();
        FontLoadingStrategy.Companion companion = FontLoadingStrategy.INSTANCE;
        if (FontLoadingStrategy.m22832f(loadingStrategy, companion.m22837b())) {
            typefaceM22750c = AndroidFontLoader_androidKt.m22750c((ResourceFont) font, this.context);
        } else {
            if (!FontLoadingStrategy.m22832f(loadingStrategy, companion.m22838c())) {
                if (FontLoadingStrategy.m22832f(loadingStrategy, companion.m22836a())) {
                    throw new UnsupportedOperationException("Unsupported Async font load path");
                }
                throw new IllegalArgumentException("Unknown loading type " + ((Object) FontLoadingStrategy.m22834h(font.getLoadingStrategy())));
            }
            try {
                Result.Companion companion2 = Result.INSTANCE;
                objM150685b = Result.m150685b(AndroidFontLoader_androidKt.m22750c((ResourceFont) font, this.context));
            } catch (Throwable th) {
                Result.Companion companion3 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th));
            }
            typefaceM22750c = (Typeface) (Result.m150690g(objM150685b) ? null : objM150685b);
        }
        return PlatformTypefaces_androidKt.m22905c(typefaceM22750c, ((ResourceFont) font).getVariationSettings(), this.context);
    }
}
