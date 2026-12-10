package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.applovin.sdk.C5388R;

/* JADX INFO: renamed from: com.applovin.impl.v4 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractActivityC5193v4 extends Activity {

    /* JADX INFO: renamed from: a */
    private C5230w4 f59794a;

    /* JADX INFO: renamed from: b */
    private FrameLayout f59795b;

    /* JADX INFO: renamed from: c */
    private ListView f59796c;

    /* JADX INFO: renamed from: com.applovin.impl.v4$a */
    class a implements AbstractViewOnClickListenerC4284dc.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4858q f59797a;

        /* JADX INFO: renamed from: com.applovin.impl.v4$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes4.dex */
        class C28243a implements AbstractC4895r.b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C4541kb f59799a;

            C28243a(C4541kb c4541kb) {
                this.f59799a = c4541kb;
            }

            @Override // com.applovin.impl.AbstractC4895r.b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo49144a(MaxCreativeDebuggerDisplayedAdActivity maxCreativeDebuggerDisplayedAdActivity) {
                maxCreativeDebuggerDisplayedAdActivity.m52572a((C5195v6) AbstractActivityC5193v4.this.f59794a.m53335d().get(this.f59799a.m49242a()), AbstractActivityC5193v4.this.f59794a.m53336e());
            }
        }

        a(C4858q c4858q) {
            this.f59797a = c4858q;
        }

        @Override // com.applovin.impl.AbstractViewOnClickListenerC4284dc.a
        /* JADX INFO: renamed from: a */
        public void mo47284a(C4541kb c4541kb, C4245cc c4245cc) {
            if (c4541kb.m49243b() != C5230w4.a.RECENT_ADS.ordinal()) {
                return;
            }
            AbstractC4895r.m50934a(AbstractActivityC5193v4.this, MaxCreativeDebuggerDisplayedAdActivity.class, this.f59797a, new C28243a(c4541kb));
        }
    }

    /* JADX INFO: renamed from: a */
    private void m53113a(int i3) {
        TextView textView = new TextView(this);
        textView.setGravity(17);
        textView.setTextSize(18.0f);
        textView.setText(i3);
        this.f59795b.addView(textView, new FrameLayout.LayoutParams(-1, -1, 17));
        this.f59795b.bringChildToFront(textView);
    }

    /* JADX INFO: renamed from: a */
    public void m53114a(C5230w4 c5230w4, C4858q c4858q) {
        this.f59794a = c5230w4;
        c5230w4.m47281a(new a(c4858q));
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("MAX Creative Debugger");
        setContentView(C5388R.layout.mediation_debugger_list_view);
        this.f59795b = (FrameLayout) findViewById(R.id.content);
        this.f59796c = (ListView) findViewById(C5388R.id.listView);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        C5230w4 c5230w4 = this.f59794a;
        if (c5230w4 != null) {
            c5230w4.m47281a((AbstractViewOnClickListenerC4284dc.a) null);
            this.f59794a.m53338g();
        }
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        C5230w4 c5230w4 = this.f59794a;
        if (c5230w4 == null) {
            finish();
            return;
        }
        this.f59796c.setAdapter((ListAdapter) c5230w4);
        C5230w4 c5230w5 = this.f59794a;
        if (c5230w5 != null && !c5230w5.m53336e().m52089v().m53705g()) {
            m53113a(C5388R.string.applovin_creative_debugger_disabled_text);
            return;
        }
        C5230w4 c5230w6 = this.f59794a;
        if (c5230w6 == null || !c5230w6.m53337f()) {
            return;
        }
        m53113a(C5388R.string.applovin_creative_debugger_no_ads_text);
    }
}
