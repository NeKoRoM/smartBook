package com.p346my.target;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.p346my.target.common.menu.MenuFactory;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.my.target.l6 */
/* JADX INFO: loaded from: classes2.dex */
public final class C17894l6 extends C17751d {

    /* JADX INFO: renamed from: g */
    public int f128459g;

    /* JADX INFO: renamed from: h */
    public a f128460h;

    /* JADX INFO: renamed from: com.my.target.l6$a */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
            int paddingLeft;
            int paddingTop;
            int paddingTop2;
            int paddingRight;
            int paddingBottom;
            int paddingBottom2;
            WeakReference weakReference = C17894l6.this.f127982f;
            C17836i c17836i = weakReference != null ? (C17836i) weakReference.get() : null;
            if (c17836i == null) {
                return;
            }
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int measuredWidth2 = c17836i.getMeasuredWidth();
            int measuredHeight2 = c17836i.getMeasuredHeight();
            int i11 = C17894l6.this.f128459g;
            if (i11 != 1) {
                if (i11 == 2) {
                    int paddingLeft2 = (measuredWidth - measuredWidth2) - view.getPaddingLeft();
                    paddingBottom = (measuredHeight - view.getPaddingBottom()) - measuredHeight2;
                    paddingRight = measuredWidth - view.getPaddingRight();
                    paddingBottom2 = measuredHeight - view.getPaddingBottom();
                    paddingLeft = paddingLeft2;
                } else if (i11 == 3) {
                    int paddingLeft3 = view.getPaddingLeft();
                    paddingBottom = (measuredHeight - view.getPaddingBottom()) - measuredHeight2;
                    int paddingLeft4 = measuredWidth2 + view.getPaddingLeft();
                    paddingBottom2 = measuredHeight - view.getPaddingBottom();
                    paddingLeft = paddingLeft3;
                    paddingRight = paddingLeft4;
                } else {
                    if (i11 == 4 || i11 == 5) {
                        return;
                    }
                    paddingLeft = (measuredWidth - measuredWidth2) - view.getPaddingLeft();
                    paddingTop2 = view.getPaddingTop();
                    paddingRight = measuredWidth - view.getPaddingRight();
                    paddingTop = measuredHeight2 + view.getPaddingTop();
                }
                paddingTop2 = paddingBottom;
                paddingTop = paddingBottom2;
            } else {
                paddingLeft = view.getPaddingLeft();
                int paddingTop3 = view.getPaddingTop();
                int paddingLeft5 = measuredWidth2 + view.getPaddingLeft();
                paddingTop = measuredHeight2 + view.getPaddingTop();
                paddingTop2 = paddingTop3;
                paddingRight = paddingLeft5;
            }
            c17836i.layout(paddingLeft, paddingTop2, paddingRight, paddingTop);
        }
    }

    public C17894l6(C17732c c17732c, MenuFactory menuFactory, C17954o2.b bVar) {
        super(c17732c, menuFactory, bVar);
        if (c17732c == null) {
            return;
        }
        this.f128460h = new a();
    }

    /* JADX INFO: renamed from: b */
    public static C17894l6 m117249b(C17732c c17732c, MenuFactory menuFactory, C17954o2.b bVar) {
        return new C17894l6(c17732c, menuFactory, bVar);
    }

    /* JADX INFO: renamed from: a */
    public void m117250a(ViewGroup viewGroup, C17836i c17836i, C17751d.a aVar, int i3) {
        this.f128459g = i3;
        if (i3 == 5) {
            C17785f c17785f = this.f127978b;
            if (c17785f != null) {
                c17785f.m116748a(aVar);
            }
            AbstractC17864ja.m117087a("NativeAdChoicesController: No need to add AdChoicesView, adChoicesPlacement is DRAWING_MANUAL");
            return;
        }
        if (this.f127977a == null) {
            if (c17836i != null) {
                m116639a(c17836i);
                return;
            }
            return;
        }
        if (c17836i == null) {
            Context context = viewGroup.getContext();
            C17836i c17836i2 = new C17836i(context);
            C17881ka.m117172b(c17836i2, "ad_choices");
            int iM117156a = C17881ka.m117156a(2, context);
            c17836i2.setPadding(iM117156a, iM117156a, iM117156a, iM117156a);
            c17836i = c17836i2;
        }
        if (c17836i.getParent() == null) {
            try {
                viewGroup.addView(c17836i);
            } catch (Throwable th) {
                AbstractC17864ja.m117087a("NativeAdChoicesController: Unable to add AdChoices View - " + th.getMessage());
            }
        }
        if (i3 != 4) {
            viewGroup.addOnLayoutChangeListener(this.f128460h);
        }
        super.m116640a(c17836i, aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m117251b(View view) {
        super.m116636a();
        a aVar = this.f128460h;
        if (aVar == null) {
            return;
        }
        view.removeOnLayoutChangeListener(aVar);
    }
}
