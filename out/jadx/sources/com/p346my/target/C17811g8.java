package com.p346my.target;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: renamed from: com.my.target.g8 */
/* JADX INFO: loaded from: classes6.dex */
public class C17811g8 extends FrameLayout implements InterfaceC17794f8, C18036t0.a, C18041t5.a {

    /* JADX INFO: renamed from: a */
    public final C18041t5 f128143a;

    /* JADX INFO: renamed from: b */
    public final LinearLayoutManager f128144b;

    /* JADX INFO: renamed from: c */
    public final C18101x1 f128145c;

    /* JADX INFO: renamed from: d */
    public InterfaceC17794f8.a f128146d;

    public C17811g8(Context context) {
        super(context);
        C18041t5 c18041t5 = new C18041t5(context);
        this.f128143a = c18041t5;
        C18036t0 c18036t0 = new C18036t0(context);
        c18036t0.m117948a(this);
        c18041t5.setLayoutManager(c18036t0);
        this.f128144b = c18036t0;
        C18101x1 c18101x1 = new C18101x1(17);
        this.f128145c = c18101x1;
        c18101x1.attachToRecyclerView(c18041t5);
        c18041t5.setHasFixedSize(true);
        c18041t5.setMoveStopListener(this);
        addView(c18041t5, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.p346my.target.C18036t0.a
    /* JADX INFO: renamed from: a */
    public void mo116854a() {
        C18101x1 c18101x1;
        int i3;
        int iFindFirstCompletelyVisibleItemPosition = this.f128144b.findFirstCompletelyVisibleItemPosition();
        View viewFindViewByPosition = iFindFirstCompletelyVisibleItemPosition >= 0 ? this.f128144b.findViewByPosition(iFindFirstCompletelyVisibleItemPosition) : null;
        if (this.f128143a.getChildCount() == 0 || viewFindViewByPosition == null || getWidth() > ((double) viewFindViewByPosition.getWidth()) * 1.7d) {
            c18101x1 = this.f128145c;
            i3 = 8388611;
        } else {
            c18101x1 = this.f128145c;
            i3 = 17;
        }
        c18101x1.m118196a(i3);
        m116857c();
    }

    @Override // com.p346my.target.InterfaceC17794f8
    /* JADX INFO: renamed from: a */
    public boolean mo116788a(int i3) {
        return i3 >= this.f128144b.findFirstCompletelyVisibleItemPosition() && i3 <= this.f128144b.findLastCompletelyVisibleItemPosition();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m116855a(View view) {
        return C17727bb.m116524a(view) < 50.0f;
    }

    @Override // com.p346my.target.C18041t5.a
    /* JADX INFO: renamed from: b */
    public void mo116856b() {
        m116857c();
    }

    @Override // com.p346my.target.InterfaceC17794f8
    /* JADX INFO: renamed from: b */
    public void mo116789b(int i3) {
        this.f128145c.m118201b(i3);
    }

    /* JADX INFO: renamed from: c */
    public final void m116857c() {
        int[] iArr;
        if (this.f128146d != null) {
            int iFindFirstVisibleItemPosition = this.f128144b.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = this.f128144b.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition < 0 || iFindLastVisibleItemPosition < 0) {
                return;
            }
            if (m116855a(this.f128144b.findViewByPosition(iFindFirstVisibleItemPosition))) {
                iFindFirstVisibleItemPosition++;
            }
            if (m116855a(this.f128144b.findViewByPosition(iFindLastVisibleItemPosition))) {
                iFindLastVisibleItemPosition--;
            }
            if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                iArr = new int[]{iFindFirstVisibleItemPosition};
            } else {
                int i3 = (iFindLastVisibleItemPosition - iFindFirstVisibleItemPosition) + 1;
                int[] iArr2 = new int[i3];
                for (int i4 = 0; i4 < i3; i4++) {
                    iArr2[i4] = iFindFirstVisibleItemPosition;
                    iFindFirstVisibleItemPosition++;
                }
                iArr = iArr2;
            }
            this.f128146d.mo116790a(iArr);
        }
    }

    public void setAdapter(@NonNull C17922n0 c17922n0) {
        this.f128143a.setAdapter(c17922n0);
    }

    @Override // com.p346my.target.InterfaceC17794f8
    public void setListener(@NonNull InterfaceC17794f8.a aVar) {
        this.f128146d = aVar;
    }
}
