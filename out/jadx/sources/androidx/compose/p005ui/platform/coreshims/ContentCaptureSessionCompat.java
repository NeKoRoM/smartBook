package androidx.compose.p005ui.platform.coreshims;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes10.dex */
@RestrictTo
public class ContentCaptureSessionCompat {

    /* JADX INFO: renamed from: a */
    private final Object f29417a;

    /* JADX INFO: renamed from: b */
    private final View f29418b;

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Bundle m21514a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static AutofillId m21515a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j3) {
            return contentCaptureSession.newAutofillId(autofillId, j3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static ViewStructure m21516b(ContentCaptureSession contentCaptureSession, View view) {
            return contentCaptureSession.newViewStructure(view);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static ViewStructure m21517c(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j3) {
            return contentCaptureSession.newVirtualViewStructure(autofillId, j3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m21518d(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
            contentCaptureSession.notifyViewAppeared(viewStructure);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        public static void m21519e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static void m21520f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    private static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m21521a(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
            contentCaptureSession.notifyViewsAppeared(list);
        }
    }

    private ContentCaptureSessionCompat(ContentCaptureSession contentCaptureSession, View view) {
        this.f29417a = contentCaptureSession;
        this.f29418b = view;
    }

    /* JADX INFO: renamed from: f */
    public static ContentCaptureSessionCompat m21508f(ContentCaptureSession contentCaptureSession, View view) {
        return new ContentCaptureSessionCompat(contentCaptureSession, view);
    }

    /* JADX INFO: renamed from: a */
    public AutofillId m21509a(long j3) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionM21545a = AbstractC1703b.m21545a(this.f29417a);
        AutofillIdCompat autofillIdCompatM21522a = ViewCompatShims.m21522a(this.f29418b);
        Objects.requireNonNull(autofillIdCompatM21522a);
        return Api29Impl.m21515a(contentCaptureSessionM21545a, autofillIdCompatM21522a.m21507a(), j3);
    }

    /* JADX INFO: renamed from: b */
    public ViewStructureCompat m21510b(AutofillId autofillId, long j3) {
        if (Build.VERSION.SDK_INT >= 29) {
            return ViewStructureCompat.m21528i(Api29Impl.m21517c(AbstractC1703b.m21545a(this.f29417a), autofillId, j3));
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void m21511c(AutofillId autofillId, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 29) {
            Api29Impl.m21519e(AbstractC1703b.m21545a(this.f29417a), autofillId, charSequence);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m21512d(List list) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            Api34Impl.m21521a(AbstractC1703b.m21545a(this.f29417a), list);
            return;
        }
        if (i3 >= 29) {
            ViewStructure viewStructureM21516b = Api29Impl.m21516b(AbstractC1703b.m21545a(this.f29417a), this.f29418b);
            Api23Impl.m21514a(viewStructureM21516b).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            Api29Impl.m21518d(AbstractC1703b.m21545a(this.f29417a), viewStructureM21516b);
            for (int i4 = 0; i4 < list.size(); i4++) {
                Api29Impl.m21518d(AbstractC1703b.m21545a(this.f29417a), AbstractC1704c.m21546a(list.get(i4)));
            }
            ViewStructure viewStructureM21516b2 = Api29Impl.m21516b(AbstractC1703b.m21545a(this.f29417a), this.f29418b);
            Api23Impl.m21514a(viewStructureM21516b2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            Api29Impl.m21518d(AbstractC1703b.m21545a(this.f29417a), viewStructureM21516b2);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m21513e(long[] jArr) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            ContentCaptureSession contentCaptureSessionM21545a = AbstractC1703b.m21545a(this.f29417a);
            AutofillIdCompat autofillIdCompatM21522a = ViewCompatShims.m21522a(this.f29418b);
            Objects.requireNonNull(autofillIdCompatM21522a);
            Api29Impl.m21520f(contentCaptureSessionM21545a, autofillIdCompatM21522a.m21507a(), jArr);
            return;
        }
        if (i3 >= 29) {
            ViewStructure viewStructureM21516b = Api29Impl.m21516b(AbstractC1703b.m21545a(this.f29417a), this.f29418b);
            Api23Impl.m21514a(viewStructureM21516b).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            Api29Impl.m21518d(AbstractC1703b.m21545a(this.f29417a), viewStructureM21516b);
            ContentCaptureSession contentCaptureSessionM21545a2 = AbstractC1703b.m21545a(this.f29417a);
            AutofillIdCompat autofillIdCompatM21522a2 = ViewCompatShims.m21522a(this.f29418b);
            Objects.requireNonNull(autofillIdCompatM21522a2);
            Api29Impl.m21520f(contentCaptureSessionM21545a2, autofillIdCompatM21522a2.m21507a(), jArr);
            ViewStructure viewStructureM21516b2 = Api29Impl.m21516b(AbstractC1703b.m21545a(this.f29417a), this.f29418b);
            Api23Impl.m21514a(viewStructureM21516b2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            Api29Impl.m21518d(AbstractC1703b.m21545a(this.f29417a), viewStructureM21516b2);
        }
    }
}
