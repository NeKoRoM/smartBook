package com.kursx.smartbook.parallator.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.parallator.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemParallatorBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f112453a;

    /* JADX INFO: renamed from: b */
    public final EditText f112454b;

    /* JADX INFO: renamed from: c */
    public final Button f112455c;

    /* JADX INFO: renamed from: d */
    public final Button f112456d;

    /* JADX INFO: renamed from: e */
    public final ImageView f112457e;

    /* JADX INFO: renamed from: f */
    public final ImageView f112458f;

    /* JADX INFO: renamed from: g */
    public final ImageView f112459g;

    /* JADX INFO: renamed from: h */
    public final Button f112460h;

    /* JADX INFO: renamed from: i */
    public final Button f112461i;

    private ItemParallatorBinding(ConstraintLayout constraintLayout, EditText editText, Button button, Button button2, ImageView imageView, ImageView imageView2, ImageView imageView3, Button button3, Button button4) {
        this.f112453a = constraintLayout;
        this.f112454b = editText;
        this.f112455c = button;
        this.f112456d = button2;
        this.f112457e = imageView;
        this.f112458f = imageView2;
        this.f112459g = imageView3;
        this.f112460h = button3;
        this.f112461i = button4;
    }

    /* JADX INFO: renamed from: a */
    public static ItemParallatorBinding m104853a(View view) {
        int i3 = R.id.f112395f;
        EditText editText = (EditText) ViewBindings.m41259a(view, i3);
        if (editText != null) {
            i3 = R.id.f112396g;
            Button button = (Button) ViewBindings.m41259a(view, i3);
            if (button != null) {
                i3 = R.id.f112399j;
                Button button2 = (Button) ViewBindings.m41259a(view, i3);
                if (button2 != null) {
                    i3 = R.id.f112402m;
                    ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
                    if (imageView != null) {
                        i3 = R.id.f112411v;
                        ImageView imageView2 = (ImageView) ViewBindings.m41259a(view, i3);
                        if (imageView2 != null) {
                            i3 = R.id.f112413x;
                            ImageView imageView3 = (ImageView) ViewBindings.m41259a(view, i3);
                            if (imageView3 != null) {
                                i3 = R.id.f112414y;
                                Button button3 = (Button) ViewBindings.m41259a(view, i3);
                                if (button3 != null) {
                                    i3 = R.id.f112389C;
                                    Button button4 = (Button) ViewBindings.m41259a(view, i3);
                                    if (button4 != null) {
                                        return new ItemParallatorBinding((ConstraintLayout) view, editText, button, button2, imageView, imageView2, imageView3, button3, button4);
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
    public ConstraintLayout getRoot() {
        return this.f112453a;
    }
}
