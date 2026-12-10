package com.p346my.target;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebSettings;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.my.target.z5 */
/* JADX INFO: loaded from: classes8.dex */
public class C18137z5 extends C17820h0 {

    /* JADX INFO: renamed from: d */
    public a f129663d;

    /* JADX INFO: renamed from: e */
    public boolean f129664e;

    /* JADX INFO: renamed from: f */
    public boolean f129665f;

    /* JADX INFO: renamed from: g */
    public int f129666g;

    /* JADX INFO: renamed from: com.my.target.z5$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo118028a(boolean z2);

        /* JADX INFO: renamed from: b */
        void mo118029b();
    }

    /* JADX INFO: renamed from: com.my.target.z5$b */
    /* JADX INFO: loaded from: classes2.dex */
    public static class b extends GestureDetector {

        /* JADX INFO: renamed from: a */
        public final View f129667a;

        /* JADX INFO: renamed from: b */
        public a f129668b;

        /* JADX INFO: renamed from: com.my.target.z5$b$a */
        /* JADX INFO: loaded from: classes5.dex */
        public interface a {
            /* JADX INFO: renamed from: a */
            void mo117793a();
        }

        public b(Context context, View view) {
            this(context, view, new GestureDetector.SimpleOnGestureListener());
        }

        public b(Context context, View view, GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
            super(context, simpleOnGestureListener);
            this.f129667a = view;
            setIsLongpressEnabled(false);
        }

        /* JADX INFO: renamed from: a */
        public void m118405a(MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1) {
                    if (this.f129668b == null) {
                        AbstractC17864ja.m117087a("MraidWebView$ViewGestureDetector: View's onUserClick() is not registered");
                        return;
                    } else {
                        AbstractC17864ja.m117087a("MraidWebView$ViewGestureDetector: Gestures - user clicked");
                        this.f129668b.mo117793a();
                        return;
                    }
                }
                if (action != 2 || !m118407a(motionEvent, this.f129667a)) {
                    return;
                }
            }
            onTouchEvent(motionEvent);
        }

        /* JADX INFO: renamed from: a */
        public void m118406a(a aVar) {
            this.f129668b = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m118407a(MotionEvent motionEvent, View view) {
            if (motionEvent == null || view == null) {
                return false;
            }
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            return x2 >= 0.0f && x2 <= ((float) view.getWidth()) && y2 >= 0.0f && y2 <= ((float) view.getHeight());
        }
    }

    public C18137z5(Context context) {
        super(context);
        this.f129664e = getVisibility() == 0;
        WebSettings settings = getSettings();
        if (settings != null) {
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setAllowFileAccess(false);
            settings.setAllowContentAccess(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
        final b bVar = new b(getContext(), this);
        bVar.m118406a(new b.a() { // from class: com.my.target.rf
            @Override // com.p346my.target.C18137z5.b.a
            /* JADX INFO: renamed from: a */
            public final void mo117793a() {
                this.f129070a.m118400i();
            }
        });
        setOnTouchListener(new View.OnTouchListener() { // from class: com.my.target.sf
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return C18137z5.m118398a(bVar, view, motionEvent);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m118398a(b bVar, View view, MotionEvent motionEvent) {
        bVar.m118405a(motionEvent);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m118400i() {
        this.f129665f = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m118401a(int i3, int i4) {
        int i5 = ((float) i3) / ((float) i4) > 1.0f ? 2 : 1;
        if (i5 != this.f129666g) {
            this.f129666g = i5;
            a aVar = this.f129663d;
            if (aVar != null) {
                aVar.mo118029b();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118402a(boolean z2) {
        AbstractC17864ja.m117087a("MraidWebView: Pause, finishing " + z2);
        if (z2) {
            m116904f();
            m116897a("");
        }
        m116902d();
    }

    /* JADX INFO: renamed from: g */
    public boolean m118403g() {
        return this.f129665f;
    }

    /* JADX INFO: renamed from: h */
    public boolean m118404h() {
        return this.f129664e;
    }

    @Override // com.p346my.target.C17820h0, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        m118401a(View.MeasureSpec.getSize(i3), View.MeasureSpec.getSize(i4));
        super.onMeasure(i3, i4);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        boolean z2 = i3 == 0;
        if (z2 != this.f129664e) {
            this.f129664e = z2;
            a aVar = this.f129663d;
            if (aVar != null) {
                aVar.mo118028a(z2);
            }
        }
    }

    @VisibleForTesting
    public void setClicked(boolean z2) {
        this.f129665f = z2;
    }

    public void setVisibilityChangedListener(@Nullable a aVar) {
        this.f129663d = aVar;
    }
}
