package coil;

import android.graphics.Bitmap;
import coil.decode.DecodeResult;
import coil.decode.Decoder;
import coil.fetch.FetchResult;
import coil.fetch.Fetcher;
import coil.p512size.Size;
import coil.request.ErrorResult;
import coil.request.ImageRequest;
import coil.request.Options;
import coil.request.SuccessResult;
import coil.transition.Transition;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u001a2\u00020\u0001:\u000278J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0011\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0012\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010\"\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\"\u0010#J1\u0010%\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001d\u001a\u0004\u0018\u00010$H\u0017¢\u0006\u0004\b%\u0010&J\u001f\u0010(\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020'H\u0017¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020'H\u0017¢\u0006\u0004\b*\u0010)J\u001f\u0010-\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+H\u0017¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+H\u0017¢\u0006\u0004\b/\u0010.J\u0017\u00100\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b0\u0010\u0006J\u001f\u00102\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000201H\u0017¢\u0006\u0004\b2\u00103J\u001f\u00105\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u000204H\u0017¢\u0006\u0004\b5\u00106ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00069À\u0006\u0003"}, m150671d2 = {"Lcoil/EventListener;", "Lcoil/request/ImageRequest$Listener;", "Lcoil/request/ImageRequest;", "request", "", "onStart", "(Lcoil/request/ImageRequest;)V", C13832nb.f102296q, "Lcoil/size/Size;", "size", CampaignEx.JSON_KEY_AD_K, "(Lcoil/request/ImageRequest;Lcoil/size/Size;)V", "", "input", "h", "(Lcoil/request/ImageRequest;Ljava/lang/Object;)V", "output", "c", "e", "", "a", "(Lcoil/request/ImageRequest;Ljava/lang/String;)V", "Lcoil/fetch/Fetcher;", "fetcher", "Lcoil/request/Options;", "options", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcoil/request/ImageRequest;Lcoil/fetch/Fetcher;Lcoil/request/Options;)V", "Lcoil/fetch/FetchResult;", "result", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcoil/request/ImageRequest;Lcoil/fetch/Fetcher;Lcoil/request/Options;Lcoil/fetch/FetchResult;)V", "Lcoil/decode/Decoder;", "decoder", "m", "(Lcoil/request/ImageRequest;Lcoil/decode/Decoder;Lcoil/request/Options;)V", "Lcoil/decode/DecodeResult;", "i", "(Lcoil/request/ImageRequest;Lcoil/decode/Decoder;Lcoil/request/Options;Lcoil/decode/DecodeResult;)V", "Landroid/graphics/Bitmap;", "j", "(Lcoil/request/ImageRequest;Landroid/graphics/Bitmap;)V", "l", "Lcoil/transition/Transition;", "transition", "f", "(Lcoil/request/ImageRequest;Lcoil/transition/Transition;)V", "g", "onCancel", "Lcoil/request/ErrorResult;", "onError", "(Lcoil/request/ImageRequest;Lcoil/request/ErrorResult;)V", "Lcoil/request/SuccessResult;", "onSuccess", "(Lcoil/request/ImageRequest;Lcoil/request/SuccessResult;)V", "Companion", "Factory", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface EventListener extends ImageRequest.Listener {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f49852a;

    /* JADX INFO: renamed from: e */
    public static final EventListener f49851e = new EventListener() { // from class: coil.EventListener$Companion$NONE$1
        @Override // coil.EventListener
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo42808a(ImageRequest imageRequest, String str) {
            AbstractC3814a.m42851e(this, imageRequest, str);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: b */
        public /* synthetic */ void mo42809b(ImageRequest imageRequest, Fetcher fetcher, Options options, FetchResult fetchResult) {
            AbstractC3814a.m42849c(this, imageRequest, fetcher, options, fetchResult);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: c */
        public /* synthetic */ void mo42810c(ImageRequest imageRequest, Object obj) {
            AbstractC3814a.m42853g(this, imageRequest, obj);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: d */
        public /* synthetic */ void mo42811d(ImageRequest imageRequest, Fetcher fetcher, Options options) {
            AbstractC3814a.m42850d(this, imageRequest, fetcher, options);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void mo42812e(ImageRequest imageRequest, Object obj) {
            AbstractC3814a.m42852f(this, imageRequest, obj);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: f */
        public /* synthetic */ void mo42813f(ImageRequest imageRequest, Transition transition) {
            AbstractC3814a.m42864r(this, imageRequest, transition);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: g */
        public /* synthetic */ void mo42814g(ImageRequest imageRequest, Transition transition) {
            AbstractC3814a.m42863q(this, imageRequest, transition);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: h */
        public /* synthetic */ void mo42815h(ImageRequest imageRequest, Object obj) {
            AbstractC3814a.m42854h(this, imageRequest, obj);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void mo42816i(ImageRequest imageRequest, Decoder decoder, Options options, DecodeResult decodeResult) {
            AbstractC3814a.m42847a(this, imageRequest, decoder, options, decodeResult);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void mo42817j(ImageRequest imageRequest, Bitmap bitmap) {
            AbstractC3814a.m42862p(this, imageRequest, bitmap);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: k */
        public /* synthetic */ void mo42818k(ImageRequest imageRequest, Size size) {
            AbstractC3814a.m42859m(this, imageRequest, size);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: l */
        public /* synthetic */ void mo42819l(ImageRequest imageRequest, Bitmap bitmap) {
            AbstractC3814a.m42861o(this, imageRequest, bitmap);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: m */
        public /* synthetic */ void mo42820m(ImageRequest imageRequest, Decoder decoder, Options options) {
            AbstractC3814a.m42848b(this, imageRequest, decoder, options);
        }

        @Override // coil.EventListener
        /* JADX INFO: renamed from: n */
        public /* synthetic */ void mo42821n(ImageRequest imageRequest) {
            AbstractC3814a.m42860n(this, imageRequest);
        }

        @Override // coil.EventListener, coil.request.ImageRequest.Listener
        public /* synthetic */ void onCancel(ImageRequest imageRequest) {
            AbstractC3814a.m42855i(this, imageRequest);
        }

        @Override // coil.EventListener, coil.request.ImageRequest.Listener
        public /* synthetic */ void onError(ImageRequest imageRequest, ErrorResult errorResult) {
            AbstractC3814a.m42856j(this, imageRequest, errorResult);
        }

        @Override // coil.EventListener, coil.request.ImageRequest.Listener
        public /* synthetic */ void onStart(ImageRequest imageRequest) {
            AbstractC3814a.m42857k(this, imageRequest);
        }

        @Override // coil.EventListener, coil.request.ImageRequest.Listener
        public /* synthetic */ void onSuccess(ImageRequest imageRequest, SuccessResult successResult) {
            AbstractC3814a.m42858l(this, imageRequest, successResult);
        }
    };

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0005"}, m150671d2 = {"Lcoil/EventListener$Companion;", "", "()V", "NONE", "Lcoil/EventListener;", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f49852a = new Companion();

        private Companion() {
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Lcoil/EventListener$Factory;", "", "Lcoil/request/ImageRequest;", "request", "Lcoil/EventListener;", "a", "(Lcoil/request/ImageRequest;)Lcoil/EventListener;", "Companion", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public interface Factory {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public static final Companion INSTANCE = Companion.f49855a;

        /* JADX INFO: renamed from: b */
        public static final Factory f49854b = new Factory() { // from class: coil.b
            @Override // coil.EventListener.Factory
            /* JADX INFO: renamed from: a */
            public final EventListener mo42822a(ImageRequest imageRequest) {
                return AbstractC3816c.m42865a(imageRequest);
            }
        };

        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0013\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0001¨\u0006\u0005"}, m150671d2 = {"Lcoil/EventListener$Factory$Companion;", "", "()V", "NONE", "Lcoil/EventListener$Factory;", "coil-base_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
        public static final class Companion {

            /* JADX INFO: renamed from: a */
            static final /* synthetic */ Companion f49855a = new Companion();

            private Companion() {
            }
        }

        /* JADX INFO: renamed from: a */
        EventListener mo42822a(ImageRequest request);
    }

    /* JADX INFO: renamed from: a */
    void mo42808a(ImageRequest request, String output);

    /* JADX INFO: renamed from: b */
    void mo42809b(ImageRequest request, Fetcher fetcher, Options options, FetchResult result);

    /* JADX INFO: renamed from: c */
    void mo42810c(ImageRequest request, Object output);

    /* JADX INFO: renamed from: d */
    void mo42811d(ImageRequest request, Fetcher fetcher, Options options);

    /* JADX INFO: renamed from: e */
    void mo42812e(ImageRequest request, Object input);

    /* JADX INFO: renamed from: f */
    void mo42813f(ImageRequest request, Transition transition);

    /* JADX INFO: renamed from: g */
    void mo42814g(ImageRequest request, Transition transition);

    /* JADX INFO: renamed from: h */
    void mo42815h(ImageRequest request, Object input);

    /* JADX INFO: renamed from: i */
    void mo42816i(ImageRequest request, Decoder decoder, Options options, DecodeResult result);

    /* JADX INFO: renamed from: j */
    void mo42817j(ImageRequest request, Bitmap input);

    /* JADX INFO: renamed from: k */
    void mo42818k(ImageRequest request, Size size);

    /* JADX INFO: renamed from: l */
    void mo42819l(ImageRequest request, Bitmap output);

    /* JADX INFO: renamed from: m */
    void mo42820m(ImageRequest request, Decoder decoder, Options options);

    /* JADX INFO: renamed from: n */
    void mo42821n(ImageRequest request);

    @Override // coil.request.ImageRequest.Listener
    void onCancel(ImageRequest request);

    @Override // coil.request.ImageRequest.Listener
    void onError(ImageRequest request, ErrorResult result);

    @Override // coil.request.ImageRequest.Listener
    void onStart(ImageRequest request);

    @Override // coil.request.ImageRequest.Listener
    void onSuccess(ImageRequest request, SuccessResult result);
}
