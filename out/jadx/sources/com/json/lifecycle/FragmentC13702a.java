package com.json.lifecycle;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;

/* JADX INFO: renamed from: com.ironsource.lifecycle.a */
/* JADX INFO: loaded from: classes6.dex */
public class FragmentC13702a extends Fragment {

    /* JADX INFO: renamed from: b */
    private static final String f101112b = "com.ironsource.lifecycle.IronsourceLifecycleFragment";

    /* JADX INFO: renamed from: a */
    private a f101113a;

    /* JADX INFO: renamed from: com.ironsource.lifecycle.a$a */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo95880a(Activity activity);

        /* JADX INFO: renamed from: b */
        void mo95881b(Activity activity);

        void onResume(Activity activity);
    }

    /* JADX INFO: renamed from: a */
    static FragmentC13702a m95874a(Activity activity) {
        return (FragmentC13702a) activity.getFragmentManager().findFragmentByTag(f101112b);
    }

    /* JADX INFO: renamed from: a */
    private void m95875a(a aVar) {
        if (aVar != null) {
            aVar.mo95881b(getActivity());
        }
    }

    /* JADX INFO: renamed from: b */
    static void m95876b(Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager == null || fragmentManager.findFragmentByTag(f101112b) != null) {
            return;
        }
        fragmentManager.beginTransaction().add(new FragmentC13702a(), f101112b).commit();
        fragmentManager.executePendingTransactions();
    }

    /* JADX INFO: renamed from: b */
    private void m95877b(a aVar) {
        if (aVar != null) {
            aVar.onResume(getActivity());
        }
    }

    /* JADX INFO: renamed from: c */
    private void m95878c(a aVar) {
        if (aVar != null) {
            aVar.mo95880a(getActivity());
        }
    }

    /* JADX INFO: renamed from: d */
    void m95879d(a aVar) {
        this.f101113a = aVar;
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m95875a(this.f101113a);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f101113a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        m95877b(this.f101113a);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        m95878c(this.f101113a);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
    }
}
