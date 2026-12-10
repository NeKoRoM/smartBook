package com.yandex.div.svg;

import android.graphics.drawable.PictureDrawable;
import android.widget.ImageView;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.images.DivImageDownloadCallback;
import com.yandex.div.core.images.DivImageLoader;
import com.yandex.div.core.images.LoadReference;
import java.io.ByteArrayInputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import p481t1.AbstractC27915a;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, m150671d2 = {"Lcom/yandex/div/svg/SvgDivImageLoader;", "Lcom/yandex/div/core/images/DivImageLoader;", "<init>", "()V", "", "imageUrl", "Lokhttp3/Call;", "f", "(Ljava/lang/String;)Lokhttp3/Call;", "", "hasSvgSupport", "()Ljava/lang/Boolean;", "Lcom/yandex/div/core/images/DivImageDownloadCallback;", "callback", "Lcom/yandex/div/core/images/LoadReference;", "loadImage", "(Ljava/lang/String;Lcom/yandex/div/core/images/DivImageDownloadCallback;)Lcom/yandex/div/core/images/LoadReference;", "loadImageBytes", "Lokhttp3/OkHttpClient;", "a", "Lokhttp3/OkHttpClient;", "httpClient", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/yandex/div/svg/SvgDecoder;", "c", "Lcom/yandex/div/svg/SvgDecoder;", "svgDecoder", "Lcom/yandex/div/svg/SvgCacheManager;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/svg/SvgCacheManager;", "svgCacheManager", "div-svg_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SvgDivImageLoader implements DivImageLoader {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final OkHttpClient httpClient = new OkHttpClient.Builder().build();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope = CoroutineScopeKt.m158408b();

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SvgDecoder svgDecoder = new SvgDecoder(false, 1, null);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SvgCacheManager svgCacheManager = new SvgCacheManager();

    /* JADX INFO: renamed from: com.yandex.div.svg.SvgDivImageLoader$loadImage$2 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.yandex.div.svg.SvgDivImageLoader$loadImage$2", m151441f = "SvgDivImageLoader.kt", m151442l = {33}, m151443m = "invokeSuspend")
    static final class C190922 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f136664l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ DivImageDownloadCallback f136665m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ SvgDivImageLoader f136666n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ String f136667o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ Call f136668p;

        /* JADX INFO: renamed from: com.yandex.div.svg.SvgDivImageLoader$loadImage$2$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Landroid/graphics/drawable/PictureDrawable;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.yandex.div.svg.SvgDivImageLoader$loadImage$2$1", m151441f = "SvgDivImageLoader.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PictureDrawable>, Object> {

            /* JADX INFO: renamed from: l */
            int f136669l;

            /* JADX INFO: renamed from: m */
            private /* synthetic */ Object f136670m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ SvgDivImageLoader f136671n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ String f136672o;

            /* JADX INFO: renamed from: p */
            final /* synthetic */ Call f136673p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(SvgDivImageLoader svgDivImageLoader, String str, Call call, Continuation continuation) {
                super(2, continuation);
                this.f136671n = svgDivImageLoader;
                this.f136672o = str;
                this.f136673p = call;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f136671n, this.f136672o, this.f136673p, continuation);
                anonymousClass1.f136670m = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM150685b;
                ResponseBody responseBodyBody;
                byte[] bArrBytes;
                PictureDrawable pictureDrawableM124451a;
                IntrinsicsKt.m151432f();
                if (this.f136669l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                Call call = this.f136673p;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM150685b = Result.m150685b(FirebasePerfOkHttpClient.execute(call));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM150685b = Result.m150685b(ResultKt.m150694a(th));
                }
                if (Result.m150690g(objM150685b)) {
                    objM150685b = null;
                }
                Response response = (Response) objM150685b;
                if (response == null || (responseBodyBody = response.body()) == null || (bArrBytes = responseBodyBody.bytes()) == null || (pictureDrawableM124451a = this.f136671n.svgDecoder.m124451a(new ByteArrayInputStream(bArrBytes))) == null) {
                    return null;
                }
                this.f136671n.svgCacheManager.m124450b(this.f136672o, pictureDrawableM124451a);
                return pictureDrawableM124451a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C190922(DivImageDownloadCallback divImageDownloadCallback, SvgDivImageLoader svgDivImageLoader, String str, Call call, Continuation continuation) {
            super(2, continuation);
            this.f136665m = divImageDownloadCallback;
            this.f136666n = svgDivImageLoader;
            this.f136667o = str;
            this.f136668p = call;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C190922(this.f136665m, this.f136666n, this.f136667o, this.f136668p, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C190922) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f136664l;
            Unit unit = null;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f136666n, this.f136667o, this.f136668p, null);
                this.f136664l = 1;
                obj = BuildersKt.m158288g(coroutineDispatcherM158454b, anonymousClass1, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            PictureDrawable pictureDrawable = (PictureDrawable) obj;
            if (pictureDrawable != null) {
                this.f136665m.mo120049b(pictureDrawable);
                unit = Unit.f175455a;
            }
            if (unit == null) {
                this.f136665m.mo120048a();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.div.svg.SvgDivImageLoader$loadImage$4 */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.yandex.div.svg.SvgDivImageLoader$loadImage$4", m151441f = "SvgDivImageLoader.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_FAIL}, m151443m = "invokeSuspend")
    final class C190934 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f136674l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Call f136676n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ ImageView f136677o;

        /* JADX INFO: renamed from: com.yandex.div.svg.SvgDivImageLoader$loadImage$4$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Landroid/graphics/drawable/PictureDrawable;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.yandex.div.svg.SvgDivImageLoader$loadImage$4$1", m151441f = "SvgDivImageLoader.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PictureDrawable>, Object> {

            /* JADX INFO: renamed from: l */
            int f136678l;

            /* JADX INFO: renamed from: m */
            private /* synthetic */ Object f136679m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ SvgDivImageLoader f136680n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ Call f136681o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(SvgDivImageLoader svgDivImageLoader, Call call, Continuation continuation) {
                super(2, continuation);
                this.f136680n = svgDivImageLoader;
                this.f136681o = call;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f136680n, this.f136681o, continuation);
                anonymousClass1.f136679m = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM150685b;
                ResponseBody responseBodyBody;
                byte[] bArrBytes;
                IntrinsicsKt.m151432f();
                if (this.f136678l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                Call call = this.f136681o;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM150685b = Result.m150685b(FirebasePerfOkHttpClient.execute(call));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM150685b = Result.m150685b(ResultKt.m150694a(th));
                }
                if (Result.m150690g(objM150685b)) {
                    objM150685b = null;
                }
                Response response = (Response) objM150685b;
                if (response == null || (responseBodyBody = response.body()) == null || (bArrBytes = responseBodyBody.bytes()) == null) {
                    return null;
                }
                return this.f136680n.svgDecoder.m124451a(new ByteArrayInputStream(bArrBytes));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C190934(Call call, ImageView imageView, Continuation continuation) {
            super(2, continuation);
            this.f136676n = call;
            this.f136677o = imageView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SvgDivImageLoader.this.new C190934(this.f136676n, this.f136677o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C190934) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f136674l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                CoroutineDispatcher coroutineDispatcherM158454b = Dispatchers.m158454b();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(SvgDivImageLoader.this, this.f136676n, null);
                this.f136674l = 1;
                obj = BuildersKt.m158288g(coroutineDispatcherM158454b, anonymousClass1, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            PictureDrawable pictureDrawable = (PictureDrawable) obj;
            if (pictureDrawable != null) {
                this.f136677o.setImageDrawable(pictureDrawable);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: f */
    private final Call m124457f(String imageUrl) {
        return this.httpClient.newCall(new Request.Builder().url(imageUrl).build());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m124458g() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m124459h(Call call) {
        Intrinsics.m151744j(call, "$call");
        call.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m124460i(SvgDivImageLoader this$0, String imageUrl, DivImageDownloadCallback callback) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(imageUrl, "$imageUrl");
        Intrinsics.m151744j(callback, "$callback");
        this$0.loadImage(imageUrl, callback);
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public Boolean hasSvgSupport() {
        return Boolean.TRUE;
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public LoadReference loadImage(String imageUrl, DivImageDownloadCallback callback) {
        Intrinsics.m151744j(imageUrl, "imageUrl");
        Intrinsics.m151744j(callback, "callback");
        final Call callM124457f = m124457f(imageUrl);
        PictureDrawable pictureDrawableM124449a = this.svgCacheManager.m124449a(imageUrl);
        if (pictureDrawableM124449a != null) {
            callback.mo120049b(pictureDrawableM124449a);
            return new LoadReference() { // from class: com.yandex.div.svg.a
                @Override // com.yandex.div.core.images.LoadReference
                public final void cancel() {
                    SvgDivImageLoader.m124458g();
                }
            };
        }
        BuildersKt__Builders_commonKt.m158294d(this.coroutineScope, null, null, new C190922(callback, this, imageUrl, callM124457f, null), 3, null);
        return new LoadReference() { // from class: com.yandex.div.svg.b
            @Override // com.yandex.div.core.images.LoadReference
            public final void cancel() {
                SvgDivImageLoader.m124459h(callM124457f);
            }
        };
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public /* synthetic */ LoadReference loadImage(String str, DivImageDownloadCallback divImageDownloadCallback, int i3) {
        return AbstractC27915a.m167485b(this, str, divImageDownloadCallback, i3);
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public LoadReference loadImageBytes(final String imageUrl, final DivImageDownloadCallback callback) {
        Intrinsics.m151744j(imageUrl, "imageUrl");
        Intrinsics.m151744j(callback, "callback");
        return new LoadReference() { // from class: com.yandex.div.svg.c
            @Override // com.yandex.div.core.images.LoadReference
            public final void cancel() {
                SvgDivImageLoader.m124460i(this.f136685a, imageUrl, callback);
            }
        };
    }

    @Override // com.yandex.div.core.images.DivImageLoader
    public /* synthetic */ LoadReference loadImageBytes(String str, DivImageDownloadCallback divImageDownloadCallback, int i3) {
        return AbstractC27915a.m167486c(this, str, divImageDownloadCallback, i3);
    }
}
