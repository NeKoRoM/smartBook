package com.yandex.div.core.view2.divs;

import android.content.Context;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import androidx.annotation.RequiresApi;
import com.bytedance.adsdk.ugeno.NjR.AlY.AbstractC5848a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.div.core.DivIdLoggingImageDownloadCallback;
import com.yandex.div.core.dagger.DivScope;
import com.yandex.div.core.images.CachedBitmap;
import com.yandex.div.core.images.DivImageLoader;
import com.yandex.div.core.images.LoadReference;
import com.yandex.div.core.util.ImageRepresentation;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivPlaceholderLoader;
import com.yandex.div.core.view2.DivViewBinder;
import com.yandex.div.core.view2.divs.widgets.DivGifImageView;
import com.yandex.div.core.view2.errors.ErrorCollector;
import com.yandex.div.core.view2.errors.ErrorCollectors;
import com.yandex.div.internal.KLog;
import com.yandex.div.internal.widget.AspectImageView;
import com.yandex.div.json.expressions.Expression;
import com.yandex.div.json.expressions.ExpressionResolver;
import com.yandex.div.logging.Severity;
import com.yandex.div2.DivAlignmentHorizontal;
import com.yandex.div2.DivAlignmentVertical;
import com.yandex.div2.DivGifImage;
import com.yandex.div2.DivImageScale;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p400io.FilesKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000  2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u000223B)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ7\u0010\u0016\u001a\u00020\u0015*\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u0019\u001a\u00020\u0015*\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010 \u001a\u00020\u0015*\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010$\u001a\u00020\u0015*\u00020\u00032\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b$\u0010%J'\u0010)\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0002H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00101¨\u00064"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivGifImageBinder;", "Lcom/yandex/div/core/view2/DivViewBinder;", "Lcom/yandex/div2/DivGifImage;", "Lcom/yandex/div/core/view2/divs/widgets/DivGifImageView;", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", "baseBinder", "Lcom/yandex/div/core/images/DivImageLoader;", "imageLoader", "Lcom/yandex/div/core/view2/DivPlaceholderLoader;", "placeholderLoader", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "errorCollectors", "<init>", "(Lcom/yandex/div/core/view2/divs/DivBaseBinder;Lcom/yandex/div/core/images/DivImageLoader;Lcom/yandex/div/core/view2/DivPlaceholderLoader;Lcom/yandex/div/core/view2/errors/ErrorCollectors;)V", "Lcom/yandex/div/json/expressions/ExpressionResolver;", "resolver", "Lcom/yandex/div/json/expressions/Expression;", "Lcom/yandex/div2/DivAlignmentHorizontal;", "horizontalAlignment", "Lcom/yandex/div2/DivAlignmentVertical;", "verticalAlignment", "", "h", "(Lcom/yandex/div/core/view2/divs/widgets/DivGifImageView;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;)V", "Lcom/yandex/div/internal/widget/AspectImageView;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/internal/widget/AspectImageView;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div/json/expressions/Expression;Lcom/yandex/div/json/expressions/Expression;)V", "Lcom/yandex/div/core/view2/Div2View;", "divView", TtmlNode.TAG_DIV, "Lcom/yandex/div/core/view2/errors/ErrorCollector;", "errorCollector", "e", "(Lcom/yandex/div/core/view2/divs/widgets/DivGifImageView;Lcom/yandex/div/core/view2/Div2View;Lcom/yandex/div/json/expressions/ExpressionResolver;Lcom/yandex/div2/DivGifImage;Lcom/yandex/div/core/view2/errors/ErrorCollector;)V", "Lcom/yandex/div/core/images/CachedBitmap;", "cachedBitmap", "g", "(Lcom/yandex/div/core/view2/divs/widgets/DivGifImageView;Lcom/yandex/div/core/images/CachedBitmap;)V", "Lcom/yandex/div/core/view2/BindingContext;", "context", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "f", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivGifImageView;Lcom/yandex/div2/DivGifImage;)V", "a", "Lcom/yandex/div/core/view2/divs/DivBaseBinder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/images/DivImageLoader;", "c", "Lcom/yandex/div/core/view2/DivPlaceholderLoader;", "Lcom/yandex/div/core/view2/errors/ErrorCollectors;", "Companion", "LoadDrawableOnPostPTask", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@DivScope
public final class DivGifImageBinder implements DivViewBinder<DivGifImage, DivGifImageView> {

    /* JADX INFO: renamed from: e */
    private static final Companion f133105e = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DivBaseBinder baseBinder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivImageLoader imageLoader;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivPlaceholderLoader placeholderLoader;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ErrorCollectors errorCollectors;

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivGifImageBinder$Companion;", "", "()V", "TAG", "", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u001d\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0012\u001a\u0004\u0018\u00010\u00032\u0016\u0010\u0011\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u0010\"\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/DivGifImageBinder$LoadDrawableOnPostPTask;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "Landroid/graphics/drawable/Drawable;", "Ljava/lang/ref/WeakReference;", "Lcom/yandex/div/core/view2/divs/widgets/DivGifImageView;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/yandex/div/core/images/CachedBitmap;", "cachedBitmap", "<init>", "(Ljava/lang/ref/WeakReference;Lcom/yandex/div/core/images/CachedBitmap;)V", "a", "()Landroid/graphics/drawable/Drawable;", "Landroid/graphics/ImageDecoder$Source;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroid/graphics/ImageDecoder$Source;", "", "params", "c", "([Ljava/lang/Void;)Landroid/graphics/drawable/Drawable;", "result", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/graphics/drawable/Drawable;)V", "Ljava/lang/ref/WeakReference;", "getView", "()Ljava/lang/ref/WeakReference;", "Lcom/yandex/div/core/images/CachedBitmap;", "getCachedBitmap", "()Lcom/yandex/div/core/images/CachedBitmap;", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    @RequiresApi
    @SourceDebugExtension
    public static final class LoadDrawableOnPostPTask extends AsyncTask<Void, Void, Drawable> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final WeakReference view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final CachedBitmap cachedBitmap;

        public LoadDrawableOnPostPTask(WeakReference view, CachedBitmap cachedBitmap) {
            Intrinsics.m151744j(view, "view");
            Intrinsics.m151744j(cachedBitmap, "cachedBitmap");
            this.view = view;
            this.cachedBitmap = cachedBitmap;
        }

        /* JADX INFO: renamed from: a */
        private final Drawable m121654a() throws IOException {
            byte[] bArrM120519b = this.cachedBitmap.m120519b();
            if (bArrM120519b == null) {
                throw new IllegalStateException("no bytes stored in cached bitmap");
            }
            DivGifImageView divGifImageView = (DivGifImageView) this.view.get();
            Context context = divGifImageView != null ? divGifImageView.getContext() : null;
            if (context == null) {
                throw new IllegalStateException("failed retrieve context");
            }
            File tempFile = File.createTempFile("if_u_see_me_in_file_system_plz_report", ".gif", context.getCacheDir());
            try {
                Intrinsics.m151743i(tempFile, "tempFile");
                FilesKt.m151504j(tempFile, bArrM120519b);
                ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(tempFile);
                Intrinsics.m151743i(sourceCreateSource, "createSource(tempFile)");
                Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(sourceCreateSource);
                Intrinsics.m151743i(drawableDecodeDrawable, "{\n                tempFi…ble(source)\n            }");
                return drawableDecodeDrawable;
            } finally {
                tempFile.delete();
            }
        }

        /* JADX INFO: renamed from: b */
        private final ImageDecoder.Source m121655b() {
            Uri uriM120520c = this.cachedBitmap.m120520c();
            String path = uriM120520c != null ? uriM120520c.getPath() : null;
            if (path == null) {
                KLog kLog = KLog.f135483a;
                if (!kLog.m123249a(Severity.ERROR)) {
                    return null;
                }
                kLog.m123250b(6, "DivGifImageBinder", "No bytes or file in cache to decode gif drawable");
                return null;
            }
            try {
                return ImageDecoder.createSource(new File(path));
            } catch (IOException e3) {
                if (!KLog.f135483a.m123249a(Severity.ERROR)) {
                    return null;
                }
                Log.e("DivGifImageBinder", "", e3);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code duplicated, block: B:23:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Drawable doInBackground(Void... params) {
            ImageDecoder.Source sourceM121655b;
            Intrinsics.m151744j(params, "params");
            try {
                return m121654a();
            } catch (IOException e3) {
                KLog kLog = KLog.f135483a;
                if (kLog.m123249a(Severity.ERROR)) {
                    kLog.m123250b(6, "DivGifImageBinder", "Failed writing bytes to temp file, exception: " + e3.getMessage());
                }
                sourceM121655b = m121655b();
                if (sourceM121655b == null) {
                    return null;
                }
                try {
                    return ImageDecoder.decodeDrawable(sourceM121655b);
                } catch (IOException e4) {
                    KLog kLog2 = KLog.f135483a;
                    if (!kLog2.m123249a(Severity.ERROR)) {
                        return null;
                    }
                    kLog2.m123250b(6, "DivGifImageBinder", "Decode drawable from uri exception " + e4.getMessage());
                    return null;
                }
            } catch (IllegalStateException e5) {
                KLog kLog3 = KLog.f135483a;
                if (kLog3.m123249a(Severity.ERROR)) {
                    kLog3.m123250b(6, "DivGifImageBinder", "Failed create drawable from bytes, exception: " + e5.getMessage());
                }
                sourceM121655b = m121655b();
                if (sourceM121655b == null) {
                    return ImageDecoder.decodeDrawable(sourceM121655b);
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Drawable result) {
            super.onPostExecute(result);
            if (result == null || !AbstractC5848a.m56489a(result)) {
                DivGifImageView divGifImageView = (DivGifImageView) this.view.get();
                if (divGifImageView != null) {
                    divGifImageView.setImage(this.cachedBitmap.m120518a());
                }
            } else {
                DivGifImageView divGifImageView2 = (DivGifImageView) this.view.get();
                if (divGifImageView2 != null) {
                    divGifImageView2.setImage(result);
                }
            }
            DivGifImageView divGifImageView3 = (DivGifImageView) this.view.get();
            if (divGifImageView3 != null) {
                divGifImageView3.m122714p();
            }
        }
    }

    public DivGifImageBinder(DivBaseBinder baseBinder, DivImageLoader imageLoader, DivPlaceholderLoader placeholderLoader, ErrorCollectors errorCollectors) {
        Intrinsics.m151744j(baseBinder, "baseBinder");
        Intrinsics.m151744j(imageLoader, "imageLoader");
        Intrinsics.m151744j(placeholderLoader, "placeholderLoader");
        Intrinsics.m151744j(errorCollectors, "errorCollectors");
        this.baseBinder = baseBinder;
        this.imageLoader = imageLoader;
        this.placeholderLoader = placeholderLoader;
        this.errorCollectors = errorCollectors;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m121649d(AspectImageView aspectImageView, ExpressionResolver expressionResolver, Expression expression, Expression expression2) {
        aspectImageView.setGravity(BaseDivViewExtensionsKt.m121333L((DivAlignmentHorizontal) expression.mo124184c(expressionResolver), (DivAlignmentVertical) expression2.mo124184c(expressionResolver)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final void m121650e(final DivGifImageView divGifImageView, final Div2View div2View, ExpressionResolver expressionResolver, DivGifImage divGifImage, ErrorCollector errorCollector) {
        Uri uri = (Uri) divGifImage.gifUrl.mo124184c(expressionResolver);
        if (Intrinsics.m151739e(uri, divGifImageView.getGifUrl())) {
            return;
        }
        divGifImageView.mo122300t();
        LoadReference loadReference = divGifImageView.getLoadReference();
        if (loadReference != null) {
            loadReference.cancel();
        }
        DivPlaceholderLoader divPlaceholderLoader = this.placeholderLoader;
        Expression expression = divGifImage.preview;
        divPlaceholderLoader.m121084b(divGifImageView, errorCollector, expression != null ? (String) expression.mo124184c(expressionResolver) : null, ((Number) divGifImage.placeholderColor.mo124184c(expressionResolver)).intValue(), false, new Function1<Drawable, Unit>() { // from class: com.yandex.div.core.view2.divs.DivGifImageBinder$applyGifImage$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121658b(Drawable drawable) {
                if (divGifImageView.m122715q() || divGifImageView.m122716r()) {
                    return;
                }
                divGifImageView.setPlaceholder(drawable);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121658b((Drawable) obj);
                return Unit.f175455a;
            }
        }, new Function1<ImageRepresentation, Unit>() { // from class: com.yandex.div.core.view2.divs.DivGifImageBinder$applyGifImage$2
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121659b(ImageRepresentation imageRepresentation) {
                if (divGifImageView.m122715q()) {
                    return;
                }
                if (imageRepresentation instanceof ImageRepresentation.Bitmap) {
                    divGifImageView.setPreview(((ImageRepresentation.Bitmap) imageRepresentation).getValue());
                } else if (imageRepresentation instanceof ImageRepresentation.PictureDrawable) {
                    divGifImageView.setPreview(((ImageRepresentation.PictureDrawable) imageRepresentation).getValue());
                }
                divGifImageView.m122717s();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121659b((ImageRepresentation) obj);
                return Unit.f175455a;
            }
        });
        divGifImageView.setGifUrl$div_release(uri);
        LoadReference loadReferenceLoadImageBytes = this.imageLoader.loadImageBytes(uri.toString(), new DivIdLoggingImageDownloadCallback(div2View) { // from class: com.yandex.div.core.view2.divs.DivGifImageBinder$applyGifImage$reference$1
            @Override // com.yandex.div.core.images.DivImageDownloadCallback
            /* JADX INFO: renamed from: a */
            public void mo120048a() {
                super.mo120048a();
                divGifImageView.setGifUrl$div_release(null);
            }

            @Override // com.yandex.div.core.images.DivImageDownloadCallback
            /* JADX INFO: renamed from: c */
            public void mo120050c(CachedBitmap cachedBitmap) {
                Intrinsics.m151744j(cachedBitmap, "cachedBitmap");
                super.mo120050c(cachedBitmap);
                if (Build.VERSION.SDK_INT >= 28) {
                    this.m121651g(divGifImageView, cachedBitmap);
                } else {
                    divGifImageView.setImage(cachedBitmap.m120518a());
                    divGifImageView.m122714p();
                }
            }
        });
        Intrinsics.m151743i(loadReferenceLoadImageBytes, "private fun DivGifImageV…ference = reference\n    }");
        div2View.m120986C(loadReferenceLoadImageBytes, divGifImageView);
        divGifImageView.setLoadReference$div_release(loadReferenceLoadImageBytes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public final void m121651g(DivGifImageView divGifImageView, CachedBitmap cachedBitmap) {
        new LoadDrawableOnPostPTask(new WeakReference(divGifImageView), cachedBitmap).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    /* JADX INFO: renamed from: h */
    private final void m121652h(final DivGifImageView divGifImageView, final ExpressionResolver expressionResolver, final Expression expression, final Expression expression2) {
        m121649d(divGifImageView, expressionResolver, expression, expression2);
        Function1<Object, Unit> function1 = new Function1<Object, Unit>() { // from class: com.yandex.div.core.view2.divs.DivGifImageBinder$observeContentAlignment$callback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121662b(Object obj) {
                Intrinsics.m151744j(obj, "<anonymous parameter 0>");
                this.f133123g.m121649d(divGifImageView, expressionResolver, expression, expression2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121662b(obj);
                return Unit.f175455a;
            }
        };
        divGifImageView.mo120776c(expression.mo124186f(expressionResolver, function1));
        divGifImageView.mo120776c(expression2.mo124186f(expressionResolver, function1));
    }

    /* JADX INFO: renamed from: f */
    public void m121653f(BindingContext context, final DivGifImageView view, final DivGifImage div) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(div, "div");
        DivGifImage div2 = view.getDiv();
        if (div == div2) {
            return;
        }
        final Div2View divView = context.getDivView();
        final ErrorCollector errorCollectorM122383a = this.errorCollectors.m122383a(divView.getDataTag(), divView.getDivData());
        final ExpressionResolver expressionResolver = context.getExpressionResolver();
        this.baseBinder.m121553M(context, view, div, div2);
        BaseDivViewExtensionsKt.m121368i(view, context, div.action, div.actions, div.longtapActions, div.doubletapActions, div.actionAnimation, div.getAccessibility());
        BaseDivViewExtensionsKt.m121402z(view, div.aspect, div2 != null ? div2.aspect : null, expressionResolver);
        view.mo120776c(div.scale.mo124187g(expressionResolver, new Function1<DivImageScale, Unit>() { // from class: com.yandex.div.core.view2.divs.DivGifImageBinder$bindView$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121660b(DivImageScale scale) {
                Intrinsics.m151744j(scale, "scale");
                view.setImageScale(BaseDivViewExtensionsKt.m121401y0(scale));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121660b((DivImageScale) obj);
                return Unit.f175455a;
            }
        }));
        m121652h(view, expressionResolver, div.contentAlignmentHorizontal, div.contentAlignmentVertical);
        view.mo120776c(div.gifUrl.mo124187g(expressionResolver, new Function1<Uri, Unit>() { // from class: com.yandex.div.core.view2.divs.DivGifImageBinder$bindView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m121661b(Uri it) {
                Intrinsics.m151744j(it, "it");
                this.f133117g.m121650e(view, divView, expressionResolver, div, errorCollectorM122383a);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m121661b((Uri) obj);
                return Unit.f175455a;
            }
        }));
    }
}
