package com.applovin.impl;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C5388R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.dc */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractViewOnClickListenerC4284dc extends BaseAdapter implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    protected Context f53947a;

    /* JADX INFO: renamed from: b */
    private List f53948b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private Map f53949c = new HashMap();

    /* JADX INFO: renamed from: d */
    private a f53950d;

    /* JADX INFO: renamed from: com.applovin.impl.dc$a */
    /* JADX INFO: loaded from: classes2.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo47284a(C4541kb c4541kb, C4245cc c4245cc);
    }

    protected AbstractViewOnClickListenerC4284dc(Context context) {
        this.f53947a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    private Drawable m47278a(View view) {
        Drawable background = view.getBackground();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(AbstractC5118t3.m52562a(C5388R.color.applovin_sdk_highlightListItemColor, this.f53947a));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[0], background);
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: a */
    private C4541kb m47279a(int i3) {
        for (int i4 = 0; i4 < mo46357b(); i4++) {
            Integer num = (Integer) this.f53949c.get(Integer.valueOf(i4));
            if (num != null) {
                if (i3 <= num.intValue() + mo46359d(i4)) {
                    return new C4541kb(i4, i3 - (num.intValue() + 1));
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    protected C4245cc mo47280a() {
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m47281a(a aVar) {
        this.f53950d = aVar;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    /* JADX INFO: renamed from: b */
    protected abstract int mo46357b();

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C4245cc getItem(int i3) {
        return (C4245cc) this.f53948b.get(i3);
    }

    /* JADX INFO: renamed from: c */
    protected abstract List mo46358c(int i3);

    /* JADX INFO: renamed from: c */
    public void m47283c() {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.xu
            @Override // java.lang.Runnable
            public final void run() {
                this.f60537b.notifyDataSetChanged();
            }
        });
    }

    /* JADX INFO: renamed from: d */
    protected abstract int mo46359d(int i3);

    /* JADX INFO: renamed from: e */
    protected abstract C4245cc mo46360e(int i3);

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f53948b.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i3) {
        return i3;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i3) {
        return getItem(i3).m46824m();
    }

    @Override // android.widget.Adapter
    public View getView(int i3, View view, ViewGroup viewGroup) {
        C4209bc c4209bc;
        C4245cc item = getItem(i3);
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(item.m46821j(), viewGroup, false);
            c4209bc = new C4209bc();
            c4209bc.f53328a = (TextView) view.findViewById(R.id.text1);
            c4209bc.f53329b = (TextView) view.findViewById(R.id.text2);
            c4209bc.f53330c = (ImageView) view.findViewById(C5388R.id.imageView);
            c4209bc.f53331d = (ImageView) view.findViewById(C5388R.id.detailImageView);
            view.setTag(c4209bc);
            view.setOnClickListener(this);
            view.setBackground(m47278a(view));
        } else {
            c4209bc = (C4209bc) view.getTag();
        }
        c4209bc.m46534a(i3);
        c4209bc.m46535a(item);
        view.setEnabled(item.mo46575o());
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return C4245cc.m46815n();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i3) {
        return getItem(i3).mo46575o();
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        int i3;
        this.f53948b = new ArrayList();
        int iMo46357b = mo46357b();
        this.f53949c = new HashMap(iMo46357b);
        C4245cc c4245ccMo47280a = mo47280a();
        if (c4245ccMo47280a != null) {
            this.f53948b.add(c4245ccMo47280a);
            i3 = 1;
        } else {
            i3 = 0;
        }
        for (int i4 = 0; i4 < iMo46357b; i4++) {
            int iMo46359d = mo46359d(i4);
            if (iMo46359d != 0) {
                this.f53948b.add(mo46360e(i4));
                this.f53948b.addAll(mo46358c(i4));
                this.f53949c.put(Integer.valueOf(i4), Integer.valueOf(i3));
                i3 += iMo46359d + 1;
            }
        }
        this.f53948b.add(new C4365fj(""));
        super.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C4209bc c4209bc = (C4209bc) view.getTag();
        C4245cc c4245ccM46536b = c4209bc.m46536b();
        C4541kb c4541kbM47279a = m47279a(c4209bc.m46533a());
        a aVar = this.f53950d;
        if (aVar == null || c4541kbM47279a == null) {
            return;
        }
        aVar.mo47284a(c4541kbM47279a, c4245ccM46536b);
    }
}
