package com.kursx.smartbook.parallator.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.kursx.smartbook.parallator.R;
import com.kursx.smartbook.shared.view.CircleMenuButton;
import com.kursx.smartbook.shared.view.DropDown;

/* JADX INFO: loaded from: classes.dex */
public final class ActivityParallatorBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    private final ConstraintLayout f112428a;

    /* JADX INFO: renamed from: b */
    public final ConstraintLayout f112429b;

    /* JADX INFO: renamed from: c */
    public final Button f112430c;

    /* JADX INFO: renamed from: d */
    public final EditText f112431d;

    /* JADX INFO: renamed from: e */
    public final TextView f112432e;

    /* JADX INFO: renamed from: f */
    public final CircleMenuButton f112433f;

    /* JADX INFO: renamed from: g */
    public final View f112434g;

    /* JADX INFO: renamed from: h */
    public final EditText f112435h;

    /* JADX INFO: renamed from: i */
    public final TextView f112436i;

    /* JADX INFO: renamed from: j */
    public final DropDown f112437j;

    /* JADX INFO: renamed from: k */
    public final RecyclerView f112438k;

    /* JADX INFO: renamed from: l */
    public final EditText f112439l;

    /* JADX INFO: renamed from: m */
    public final EditText f112440m;

    /* JADX INFO: renamed from: n */
    public final Button f112441n;

    /* JADX INFO: renamed from: o */
    public final CircleMenuButton f112442o;

    /* JADX INFO: renamed from: p */
    public final Group f112443p;

    /* JADX INFO: renamed from: q */
    public final Barrier f112444q;

    /* JADX INFO: renamed from: r */
    public final DropDown f112445r;

    /* JADX INFO: renamed from: s */
    public final ImageView f112446s;

    /* JADX INFO: renamed from: t */
    public final CardView f112447t;

    /* JADX INFO: renamed from: u */
    public final View f112448u;

    private ActivityParallatorBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, Button button, EditText editText, TextView textView, CircleMenuButton circleMenuButton, View view, EditText editText2, TextView textView2, DropDown dropDown, RecyclerView recyclerView, EditText editText3, EditText editText4, Button button2, CircleMenuButton circleMenuButton2, Group group, Barrier barrier, DropDown dropDown2, ImageView imageView, CardView cardView, View view2) {
        this.f112428a = constraintLayout;
        this.f112429b = constraintLayout2;
        this.f112430c = button;
        this.f112431d = editText;
        this.f112432e = textView;
        this.f112433f = circleMenuButton;
        this.f112434g = view;
        this.f112435h = editText2;
        this.f112436i = textView2;
        this.f112437j = dropDown;
        this.f112438k = recyclerView;
        this.f112439l = editText3;
        this.f112440m = editText4;
        this.f112441n = button2;
        this.f112442o = circleMenuButton2;
        this.f112443p = group;
        this.f112444q = barrier;
        this.f112445r = dropDown2;
        this.f112446s = imageView;
        this.f112447t = cardView;
        this.f112448u = view2;
    }

    /* JADX INFO: renamed from: a */
    public static ActivityParallatorBinding m104849a(View view) {
        View viewM41259a;
        View viewM41259a2;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i3 = R.id.f112390a;
        Button button = (Button) ViewBindings.m41259a(view, i3);
        if (button != null) {
            i3 = R.id.f112391b;
            EditText editText = (EditText) ViewBindings.m41259a(view, i3);
            if (editText != null) {
                i3 = R.id.f112392c;
                TextView textView = (TextView) ViewBindings.m41259a(view, i3);
                if (textView != null) {
                    i3 = R.id.f112393d;
                    CircleMenuButton circleMenuButton = (CircleMenuButton) ViewBindings.m41259a(view, i3);
                    if (circleMenuButton != null && (viewM41259a = ViewBindings.m41259a(view, (i3 = R.id.f112394e))) != null) {
                        i3 = R.id.f112397h;
                        EditText editText2 = (EditText) ViewBindings.m41259a(view, i3);
                        if (editText2 != null) {
                            i3 = R.id.f112398i;
                            TextView textView2 = (TextView) ViewBindings.m41259a(view, i3);
                            if (textView2 != null) {
                                i3 = R.id.f112400k;
                                DropDown dropDown = (DropDown) ViewBindings.m41259a(view, i3);
                                if (dropDown != null) {
                                    i3 = R.id.f112401l;
                                    RecyclerView recyclerView = (RecyclerView) ViewBindings.m41259a(view, i3);
                                    if (recyclerView != null) {
                                        i3 = R.id.f112403n;
                                        EditText editText3 = (EditText) ViewBindings.m41259a(view, i3);
                                        if (editText3 != null) {
                                            i3 = R.id.f112405p;
                                            EditText editText4 = (EditText) ViewBindings.m41259a(view, i3);
                                            if (editText4 != null) {
                                                i3 = R.id.f112407r;
                                                Button button2 = (Button) ViewBindings.m41259a(view, i3);
                                                if (button2 != null) {
                                                    i3 = R.id.f112408s;
                                                    CircleMenuButton circleMenuButton2 = (CircleMenuButton) ViewBindings.m41259a(view, i3);
                                                    if (circleMenuButton2 != null) {
                                                        i3 = R.id.f112409t;
                                                        Group group = (Group) ViewBindings.m41259a(view, i3);
                                                        if (group != null) {
                                                            i3 = R.id.f112410u;
                                                            Barrier barrier = (Barrier) ViewBindings.m41259a(view, i3);
                                                            if (barrier != null) {
                                                                i3 = R.id.f112412w;
                                                                DropDown dropDown2 = (DropDown) ViewBindings.m41259a(view, i3);
                                                                if (dropDown2 != null) {
                                                                    i3 = R.id.f112415z;
                                                                    ImageView imageView = (ImageView) ViewBindings.m41259a(view, i3);
                                                                    if (imageView != null) {
                                                                        i3 = R.id.f112387A;
                                                                        CardView cardView = (CardView) ViewBindings.m41259a(view, i3);
                                                                        if (cardView != null && (viewM41259a2 = ViewBindings.m41259a(view, (i3 = R.id.f112388B))) != null) {
                                                                            return new ActivityParallatorBinding(constraintLayout, constraintLayout, button, editText, textView, circleMenuButton, viewM41259a, editText2, textView2, dropDown, recyclerView, editText3, editText4, button2, circleMenuButton2, group, barrier, dropDown2, imageView, cardView, viewM41259a2);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    @Override // androidx.viewbinding.ViewBinding
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.f112428a;
    }
}
