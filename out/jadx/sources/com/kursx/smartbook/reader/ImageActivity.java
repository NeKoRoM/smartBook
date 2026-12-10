package com.kursx.smartbook.reader;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.p504lifecycle.LifecycleOwnerKt;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.kursx.fb2.Binary;
import com.kursx.smartbook.shared.BaseActivity;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.BuildConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/reader/ImageActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "f", "Companion", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ImageActivity extends BaseActivity {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g */
    private static Binary f112764g;

    /* JADX INFO: renamed from: h */
    private static Bitmap f112765h;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/reader/ImageActivity$Companion;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "Lcom/kursx/fb2/Binary;", BuildConfig.SDK_DEPENDENCY, "Lcom/kursx/fb2/Binary;", "getBinary", "()Lcom/kursx/fb2/Binary;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/fb2/Binary;)V", "Landroid/graphics/Bitmap;", "bitmap", "Landroid/graphics/Bitmap;", "getBitmap", "()Landroid/graphics/Bitmap;", "c", "(Landroid/graphics/Bitmap;)V", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m105041a() {
            return Util.f118038a.m108589d() + "t";
        }

        /* JADX INFO: renamed from: b */
        public final void m105042b(Binary binary) {
            ImageActivity.f112764g = binary;
        }

        /* JADX INFO: renamed from: c */
        public final void m105043c(Bitmap bitmap) {
            ImageActivity.f112765h = bitmap;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.reader.ImageActivity$onCreate$1 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.ImageActivity$onCreate$1", m151441f = "ImageActivity.kt", m151442l = {40, 43}, m151443m = "invokeSuspend")
    static final class C151361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f112766l;

        /* JADX INFO: renamed from: m */
        int f112767m;

        /* JADX INFO: renamed from: n */
        Object f112768n;

        /* JADX INFO: renamed from: o */
        int f112769o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ FrameLayout f112770p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C151361(FrameLayout frameLayout, Continuation continuation) {
            super(2, continuation);
            this.f112770p = frameLayout;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C151361(this.f112770p, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C151361) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003f  */
        /* JADX WARN: Code duplicated, block: B:17:0x0056 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0054 -> B:18:0x0057). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.m151432f()
                int r1 = r8.f112769o
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                int r1 = r8.f112767m
                int r4 = r8.f112766l
                java.lang.Object r5 = r8.f112768n
                android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
                kotlin.ResultKt.m150695b(r9)
                goto L57
            L1a:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L22:
                kotlin.ResultKt.m150695b(r9)
                goto L34
            L26:
                kotlin.ResultKt.m150695b(r9)
                r8.f112769o = r3
                r4 = 250(0xfa, double:1.235E-321)
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.m158438b(r4, r8)
                if (r9 != r0) goto L34
                return r0
            L34:
                android.widget.FrameLayout r9 = r8.f112770p
                r1 = 70
                r4 = 0
                r5 = r9
                r1 = 0
                r4 = 70
            L3d:
                if (r1 >= r4) goto L59
                float r9 = (float) r1
                r6 = 1120403456(0x42c80000, float:100.0)
                float r9 = r9 / r6
                r5.setAlpha(r9)
                r8.f112768n = r5
                r8.f112766l = r4
                r8.f112767m = r1
                r8.f112769o = r2
                r6 = 10
                java.lang.Object r9 = kotlinx.coroutines.DelayKt.m158438b(r6, r8)
                if (r9 != r0) goto L57
                return r0
            L57:
                int r1 = r1 + r3
                goto L3d
            L59:
                kotlin.Unit r9 = kotlin.Unit.f175455a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.reader.ImageActivity.C151361.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final Unit m105037u0(ImageView imageView, int i3) {
        ViewExtensionsKt.m108768A(imageView, null, Integer.valueOf(i3), null, null, 13, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final Unit m105038v0(ImageView imageView, int i3) {
        ViewExtensionsKt.m108768A(imageView, null, Integer.valueOf(i3), null, Integer.valueOf(i3), 5, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public static final Unit m105039w0(ImageActivity imageActivity, View it) {
        Intrinsics.m151744j(it, "it");
        imageActivity.finish();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static final void m105040x0(ImageActivity imageActivity, View view) {
        imageActivity.finish();
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f112866l);
        View viewFindViewById = findViewById(R.id.f112844p);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C151361((FrameLayout) viewFindViewById, null), 3, null);
        View viewFindViewById2 = findViewById(R.id.f112802L);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.f112843o);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        final ImageView imageView = (ImageView) viewFindViewById3;
        SoftKeysPanel.m108464p(SoftKeysPanel.f117961a, this, new Function1() { // from class: com.kursx.smartbook.reader.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageActivity.m105037u0(imageView, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.reader.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageActivity.m105038v0(imageView, ((Integer) obj).intValue());
            }
        }, null, null, 24, null);
        if (Build.VERSION.SDK_INT < 30) {
            getWindow().setFlags(512, 512);
        } else {
            getWindow().setDecorFitsSystemWindows(false);
        }
        ActivityExtensionsKt.m108700g(this, R.id.f112843o, new Function1() { // from class: com.kursx.smartbook.reader.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ImageActivity.m105039w0(this.f113602b, (View) obj);
            }
        });
        try {
            Bitmap bitmap = f112765h;
            if (bitmap != null) {
                Intrinsics.m151741g(bitmap);
                subsamplingScaleImageView.setImage(ImageSource.m60641b(bitmap));
            } else {
                Binary binary = f112764g;
                if (binary != null) {
                    Intrinsics.m151741g(binary);
                    byte[] bArrDecode = Base64.decode(binary.m99280c(), 0);
                    f112764g = null;
                    subsamplingScaleImageView.setImage(ImageSource.m60641b(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length)));
                } else if (getIntent().hasExtra("output")) {
                    String stringExtra = getIntent().getStringExtra("output");
                    if (stringExtra != null) {
                        subsamplingScaleImageView.setImage(ImageSource.m60643n(stringExtra));
                    }
                } else {
                    finish();
                }
            }
        } catch (OutOfMemoryError unused) {
            mo102079B(com.kursx.smartbook.shared.R.string.f117709b5);
        }
        subsamplingScaleImageView.setMaxScale(5.0f);
        subsamplingScaleImageView.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ImageActivity.m105040x0(this.f113621b, view);
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        f112764g = null;
        f112765h = null;
    }
}
