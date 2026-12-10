package androidx.fragment.app;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;

/* JADX INFO: loaded from: classes10.dex */
public class ListFragment extends Fragment {

    /* JADX INFO: renamed from: b */
    private final Handler f37940b = new Handler();

    /* JADX INFO: renamed from: c */
    private final Runnable f37941c = new Runnable() { // from class: androidx.fragment.app.ListFragment.1
        @Override // java.lang.Runnable
        public void run() {
            ListView listView = ListFragment.this.f37944g;
            listView.focusableViewAvailable(listView);
        }
    };

    /* JADX INFO: renamed from: d */
    private final AdapterView.OnItemClickListener f37942d = new AdapterView.OnItemClickListener() { // from class: androidx.fragment.app.ListFragment.2
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i3, long j3) {
            ListFragment.this.m31187R((ListView) adapterView, view, i3, j3);
        }
    };

    /* JADX INFO: renamed from: f */
    ListAdapter f37943f;

    /* JADX INFO: renamed from: g */
    ListView f37944g;

    /* JADX INFO: renamed from: h */
    View f37945h;

    /* JADX INFO: renamed from: i */
    TextView f37946i;

    /* JADX INFO: renamed from: j */
    View f37947j;

    /* JADX INFO: renamed from: k */
    View f37948k;

    /* JADX INFO: renamed from: l */
    CharSequence f37949l;

    /* JADX INFO: renamed from: m */
    boolean f37950m;

    /* JADX INFO: renamed from: Q */
    private void m31185Q() {
        if (this.f37944g != null) {
            return;
        }
        View view = getView();
        if (view == null) {
            throw new IllegalStateException("Content view not yet created");
        }
        if (view instanceof ListView) {
            this.f37944g = (ListView) view;
        } else {
            TextView textView = (TextView) view.findViewById(16711681);
            this.f37946i = textView;
            if (textView == null) {
                this.f37945h = view.findViewById(R.id.empty);
            } else {
                textView.setVisibility(8);
            }
            this.f37947j = view.findViewById(16711682);
            this.f37948k = view.findViewById(16711683);
            View viewFindViewById = view.findViewById(R.id.list);
            if (!(viewFindViewById instanceof ListView)) {
                if (viewFindViewById != null) {
                    throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
            }
            ListView listView = (ListView) viewFindViewById;
            this.f37944g = listView;
            View view2 = this.f37945h;
            if (view2 != null) {
                listView.setEmptyView(view2);
            } else {
                CharSequence charSequence = this.f37949l;
                if (charSequence != null) {
                    this.f37946i.setText(charSequence);
                    this.f37944g.setEmptyView(this.f37946i);
                }
            }
        }
        this.f37950m = true;
        this.f37944g.setOnItemClickListener(this.f37942d);
        ListAdapter listAdapter = this.f37943f;
        if (listAdapter != null) {
            this.f37943f = null;
            m31188S(listAdapter);
        } else if (this.f37947j != null) {
            m31186T(false, false);
        }
        this.f37940b.post(this.f37941c);
    }

    /* JADX INFO: renamed from: T */
    private void m31186T(boolean z2, boolean z3) {
        m31185Q();
        View view = this.f37947j;
        if (view == null) {
            throw new IllegalStateException("Can't be used with a custom content view");
        }
        if (this.f37950m == z2) {
            return;
        }
        this.f37950m = z2;
        if (z2) {
            if (z3) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
                this.f37948k.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            } else {
                view.clearAnimation();
                this.f37948k.clearAnimation();
            }
            this.f37947j.setVisibility(8);
            this.f37948k.setVisibility(0);
            return;
        }
        if (z3) {
            view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
            this.f37948k.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
        } else {
            view.clearAnimation();
            this.f37948k.clearAnimation();
        }
        this.f37947j.setVisibility(0);
        this.f37948k.setVisibility(8);
    }

    /* JADX INFO: renamed from: R */
    public void m31187R(ListView listView, View view, int i3, long j3) {
    }

    /* JADX INFO: renamed from: S */
    public void m31188S(ListAdapter listAdapter) {
        boolean z2 = this.f37943f != null;
        this.f37943f = listAdapter;
        ListView listView = this.f37944g;
        if (listView != null) {
            listView.setAdapter(listAdapter);
            if (this.f37950m || z2) {
                return;
            }
            m31186T(true, requireView().getWindowToken() != null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setId(16711682);
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(contextRequireContext, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(contextRequireContext);
        frameLayout2.setId(16711683);
        TextView textView = new TextView(contextRequireContext);
        textView.setId(16711681);
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(contextRequireContext);
        listView.setId(R.id.list);
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.f37940b.removeCallbacks(this.f37941c);
        this.f37944g = null;
        this.f37950m = false;
        this.f37948k = null;
        this.f37947j = null;
        this.f37945h = null;
        this.f37946i = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        m31185Q();
    }
}
