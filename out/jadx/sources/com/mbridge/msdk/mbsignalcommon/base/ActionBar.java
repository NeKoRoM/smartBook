package com.mbridge.msdk.mbsignalcommon.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes13.dex */
public class ActionBar extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    private WebView f124024a;

    /* JADX INFO: renamed from: com.mbridge.msdk.mbsignalcommon.base.ActionBar$a */
    public interface InterfaceC16589a {
        /* JADX INFO: renamed from: a */
        View m113451a();

        /* JADX INFO: renamed from: a */
        void m113452a(View view, WebView webView);
    }

    public ActionBar(Context context) {
        super(context);
    }

    public ActionBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void addAction(InterfaceC16589a interfaceC16589a) {
        addAction(interfaceC16589a, getChildCount());
    }

    public void addAction(InterfaceC16589a interfaceC16589a, int i3) {
        View viewNewActionItem;
        View viewM113451a = interfaceC16589a.m113451a();
        if (viewM113451a != null) {
            viewNewActionItem = newActionItem();
            ((ViewGroup) ((ViewGroup) viewNewActionItem).getChildAt(0)).addView(viewM113451a);
            viewM113451a.setTag(interfaceC16589a);
            viewM113451a.setOnClickListener(this);
        } else {
            viewNewActionItem = null;
        }
        addView(viewNewActionItem, i3);
    }

    public int getActionCount() {
        return getChildCount();
    }

    public WebView getWebView() {
        return this.f124024a;
    }

    public View newActionItem() {
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.weight = 1.0f;
        linearLayout.setLayoutParams(layoutParams);
        View frameLayout = new FrameLayout(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        frameLayout.setLayoutParams(layoutParams2);
        linearLayout.addView(frameLayout);
        return linearLayout;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof InterfaceC16589a) {
            ((InterfaceC16589a) tag).m113452a(view, this.f124024a);
        }
    }

    public boolean removeAction(InterfaceC16589a interfaceC16589a) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null) {
                Object tag = childAt.getTag();
                if ((tag instanceof InterfaceC16589a) && tag.equals(interfaceC16589a)) {
                    removeView(childAt);
                    return true;
                }
            }
        }
        return false;
    }

    public void removeActionAt(int i3) {
        if (i3 < 0 || i3 >= getChildCount()) {
            return;
        }
        removeViewAt(i3);
    }

    public void removeAllActions() {
        removeAllViews();
    }

    public void setWebView(WebView webView) {
        this.f124024a = webView;
    }
}
