package androidx.core.view.contentcapture;

import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.platform.coreshims.AbstractC1703b;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class ContentCaptureSessionCompat {

    /* JADX INFO: renamed from: a */
    private final Object f36170a;

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class Api23Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Bundle m28524a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @RequiresApi
    private static class Api29Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static AutofillId m28525a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j3) {
            return contentCaptureSession.newAutofillId(autofillId, j3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static ViewStructure m28526b(ContentCaptureSession contentCaptureSession, View view) {
            return contentCaptureSession.newViewStructure(view);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static ViewStructure m28527c(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j3) {
            return contentCaptureSession.newVirtualViewStructure(autofillId, j3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static void m28528d(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
            contentCaptureSession.notifyViewAppeared(viewStructure);
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        public static void m28529e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static void m28530f(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    private static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m28531a(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
            contentCaptureSession.notifyViewsAppeared(list);
        }
    }

    /* JADX INFO: renamed from: a */
    public ContentCaptureSession m28523a() {
        return AbstractC1703b.m21545a(this.f36170a);
    }
}
