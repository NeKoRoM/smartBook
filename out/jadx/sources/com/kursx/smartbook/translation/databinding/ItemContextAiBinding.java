package com.kursx.smartbook.translation.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.translation.R;

/* JADX INFO: loaded from: classes12.dex */
public final class ItemContextAiBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ScrollView f120232a;

    /* JADX INFO: renamed from: b */
    public final Button f120233b;

    /* JADX INFO: renamed from: c */
    public final Button f120234c;

    /* JADX INFO: renamed from: d */
    public final Button f120235d;

    /* JADX INFO: renamed from: e */
    public final Button f120236e;

    /* JADX INFO: renamed from: f */
    public final Button f120237f;

    /* JADX INFO: renamed from: g */
    public final Button f120238g;

    /* JADX INFO: renamed from: h */
    public final ProgressBar f120239h;

    /* JADX INFO: renamed from: i */
    public final TextView f120240i;

    /* JADX INFO: renamed from: j */
    public final Button f120241j;

    /* JADX INFO: renamed from: k */
    public final Button f120242k;

    /* JADX INFO: renamed from: l */
    public final Button f120243l;

    /* JADX INFO: renamed from: m */
    public final Button f120244m;

    /* JADX INFO: renamed from: n */
    public final TextView f120245n;

    /* JADX INFO: renamed from: o */
    public final TextView f120246o;

    private ItemContextAiBinding(ScrollView scrollView, Button button, Button button2, Button button3, Button button4, Button button5, Button button6, ProgressBar progressBar, TextView textView, Button button7, Button button8, Button button9, Button button10, TextView textView2, TextView textView3) {
        this.f120232a = scrollView;
        this.f120233b = button;
        this.f120234c = button2;
        this.f120235d = button3;
        this.f120236e = button4;
        this.f120237f = button5;
        this.f120238g = button6;
        this.f120239h = progressBar;
        this.f120240i = textView;
        this.f120241j = button7;
        this.f120242k = button8;
        this.f120243l = button9;
        this.f120244m = button10;
        this.f120245n = textView2;
        this.f120246o = textView3;
    }

    /* JADX INFO: renamed from: a */
    public static ItemContextAiBinding m110238a(View view) {
        int i3 = R.id.f119810k;
        Button button = (Button) ViewBindings.m41259a(view, i3);
        if (button != null) {
            i3 = R.id.f119812l;
            Button button2 = (Button) ViewBindings.m41259a(view, i3);
            if (button2 != null) {
                i3 = R.id.f119814m;
                Button button3 = (Button) ViewBindings.m41259a(view, i3);
                if (button3 != null) {
                    i3 = R.id.f119816n;
                    Button button4 = (Button) ViewBindings.m41259a(view, i3);
                    if (button4 != null) {
                        i3 = R.id.f119832v;
                        Button button5 = (Button) ViewBindings.m41259a(view, i3);
                        if (button5 != null) {
                            i3 = R.id.f119838y;
                            Button button6 = (Button) ViewBindings.m41259a(view, i3);
                            if (button6 != null) {
                                i3 = R.id.f119755H;
                                ProgressBar progressBar = (ProgressBar) ViewBindings.m41259a(view, i3);
                                if (progressBar != null) {
                                    i3 = R.id.f119775R;
                                    TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                                    if (textView != null) {
                                        i3 = R.id.f119795c0;
                                        Button button7 = (Button) ViewBindings.m41259a(view, i3);
                                        if (button7 != null) {
                                            i3 = R.id.f119839y0;
                                            Button button8 = (Button) ViewBindings.m41259a(view, i3);
                                            if (button8 != null) {
                                                i3 = R.id.f119841z0;
                                                Button button9 = (Button) ViewBindings.m41259a(view, i3);
                                                if (button9 != null) {
                                                    i3 = R.id.f119742A0;
                                                    Button button10 = (Button) ViewBindings.m41259a(view, i3);
                                                    if (button10 != null) {
                                                        i3 = R.id.f119744B0;
                                                        TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                                                        if (textView2 != null) {
                                                            i3 = R.id.f119774Q0;
                                                            TextView textView3 = (TextView) ViewBindings.m41259a(view, i3);
                                                            if (textView3 != null) {
                                                                return new ItemContextAiBinding((ScrollView) view, button, button2, button3, button4, button5, button6, progressBar, textView, button7, button8, button9, button10, textView2, textView3);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ScrollView getRoot() {
        return this.f120232a;
    }
}
