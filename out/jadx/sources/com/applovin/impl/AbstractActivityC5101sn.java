package com.applovin.impl;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.C5388R;

/* JADX INFO: renamed from: com.applovin.impl.sn */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractActivityC5101sn extends AbstractActivityC4910re {

    /* JADX INFO: renamed from: a */
    private C5018j f59115a;

    /* JADX INFO: renamed from: b */
    private String f59116b;

    /* JADX INFO: renamed from: c */
    private String f59117c;

    /* JADX INFO: renamed from: a */
    private void m52527a() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", this.f59117c);
        intent.putExtra("android.intent.extra.TITLE", this.f59116b);
        intent.putExtra("android.intent.extra.SUBJECT", this.f59116b);
        startActivity(Intent.createChooser(intent, null));
    }

    @Override // com.applovin.impl.AbstractActivityC4910re
    protected C5018j getSdk() {
        return this.f59115a;
    }

    public void initialize(String str, String str2, C5018j c5018j) {
        this.f59115a = c5018j;
        this.f59116b = str;
        this.f59117c = str2;
    }

    @Override // com.applovin.impl.AbstractActivityC4910re, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5388R.layout.mediation_debugger_text_view_activity);
        setTitle(this.f59116b);
        ((TextView) findViewById(C5388R.id.textView)).setText(this.f59117c);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C5388R.menu.mediation_debugger_activity_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (C5388R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        m52527a();
        return true;
    }
}
