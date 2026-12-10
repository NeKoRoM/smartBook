package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.C5388R;

/* JADX INFO: renamed from: com.applovin.impl.t6 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractActivityC5121t6 extends Activity {

    /* JADX INFO: renamed from: a */
    private C5195v6 f59177a;

    /* JADX INFO: renamed from: b */
    private C5018j f59178b;

    /* JADX INFO: renamed from: c */
    private TextView f59179c;

    /* JADX INFO: renamed from: d */
    private Button f59180d;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m52568a(View view) {
        this.f59178b.m52089v().m53702a(this.f59177a, (Context) this, true);
    }

    /* JADX INFO: renamed from: a */
    private boolean m52570a() {
        return (this.f59177a == null || this.f59178b == null) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private void m52571b() {
        C4828pc c4828pc = new C4828pc();
        c4828pc.m50666a(this.f59178b.m52089v().m53701a(this.f59177a));
        String strM53703b = this.f59178b.m52089v().m53703b(this.f59177a.m53117a());
        if (strM53703b != null) {
            c4828pc.m50666a("\nBid Response Preview:\n");
            c4828pc.m50666a(strM53703b);
        }
        TextView textView = (TextView) findViewById(C5388R.id.email_report_tv);
        this.f59179c = textView;
        textView.setText(c4828pc.toString());
        this.f59179c.setTextColor(-16777216);
    }

    /* JADX INFO: renamed from: a */
    public void m52572a(C5195v6 c5195v6, C5018j c5018j) {
        this.f59177a = c5195v6;
        this.f59178b = c5018j;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!m52570a()) {
            finish();
            return;
        }
        setTitle(this.f59177a.m53119c() + " - " + this.f59177a.m53120d());
        setContentView(C5388R.layout.creative_debugger_displayed_ad_detail_activity);
        m52571b();
        Button button = (Button) findViewById(C5388R.id.report_ad_button);
        this.f59180d = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.y50
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f60625b.m52568a(view);
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C5388R.menu.creative_debugger_displayed_ad_activity_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (!m52570a()) {
            finish();
            return false;
        }
        if (C5388R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        this.f59178b.m52089v().m53702a(this.f59177a, (Context) this, false);
        return true;
    }
}
