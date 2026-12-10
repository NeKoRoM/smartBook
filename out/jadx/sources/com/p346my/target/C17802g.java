package com.p346my.target;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.StateSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.TranslateAnimation;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.recyclerview.widget.RecyclerView;
import com.p346my.target.common.menu.Menu;
import com.p346my.target.common.menu.MenuAction;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.g */
/* JADX INFO: loaded from: classes10.dex */
public final class C17802g extends FrameLayout implements DialogC17870k.a {

    /* JADX INFO: renamed from: a */
    public final ListView f128119a;

    /* JADX INFO: renamed from: b */
    public final View f128120b;

    /* JADX INFO: renamed from: c */
    public final int f128121c;

    /* JADX INFO: renamed from: d */
    public final int f128122d;

    /* JADX INFO: renamed from: e */
    public final List f128123e;

    /* JADX INFO: renamed from: f */
    public final WeakReference f128124f;

    /* JADX INFO: renamed from: g */
    public View f128125g;

    /* JADX INFO: renamed from: h */
    public WeakReference f128126h;

    /* JADX INFO: renamed from: i */
    public MenuAction f128127i;

    /* JADX INFO: renamed from: com.my.target.g$a */
    /* JADX INFO: loaded from: classes3.dex */
    public static class a extends BaseAdapter {

        /* JADX INFO: renamed from: a */
        public final List f128128a;

        /* JADX INFO: renamed from: b */
        public final WeakReference f128129b;

        public a(List list, WeakReference weakReference) {
            this.f128128a = list;
            this.f128129b = weakReference;
        }

        /* JADX INFO: renamed from: a */
        public static Drawable m116816a(C17881ka c17881ka, boolean z2) {
            GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
            GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{-1, -1});
            GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{-3158065, -3158065});
            if (z2) {
                float fM117183b = c17881ka.m117183b(8);
                float[] fArr = {fM117183b, fM117183b, fM117183b, fM117183b, 0.0f, 0.0f, 0.0f, 0.0f};
                gradientDrawable.setCornerRadii(fArr);
                gradientDrawable2.setCornerRadii(fArr);
            }
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable2);
            int[] iArr = StateSet.WILD_CARD;
            stateListDrawable.addState(iArr, gradientDrawable);
            return new RippleDrawable(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, iArr}, new int[]{C17881ka.m117154a(-3158065), C17881ka.m117154a(-1)}), stateListDrawable, null);
        }

        /* JADX INFO: renamed from: a */
        public View m116817a(String str, boolean z2, Context context, View.OnClickListener onClickListener) {
            Button button = new Button(context);
            button.setOnClickListener(onClickListener);
            C17881ka c17881kaM117180e = C17881ka.m117180e(context);
            int iM117183b = c17881kaM117180e.m117183b(24);
            button.setPadding(iM117183b, button.getPaddingTop(), iM117183b, button.getPaddingBottom());
            button.setAllCaps(false);
            button.setStateListAnimator(null);
            button.setLines(1);
            button.setTextColor(-16777216);
            button.setEllipsize(TextUtils.TruncateAt.END);
            button.setTypeface(null, 0);
            button.setGravity(8388627);
            button.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            button.setBackground(m116816a(c17881kaM117180e, z2));
            button.setText(str);
            return button;
        }

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ void m116818a(int i3, View view) {
            if (i3 < 0 || i3 >= this.f128128a.size()) {
                return;
            }
            MenuAction menuAction = (MenuAction) this.f128128a.get(i3);
            Menu.Listener listener = (Menu.Listener) this.f128129b.get();
            if (listener == null) {
                return;
            }
            listener.onActionClick(menuAction);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f128128a.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i3) {
            return this.f128128a.get(i3);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i3) {
            return i3;
        }

        @Override // android.widget.Adapter
        public View getView(final int i3, View view, ViewGroup viewGroup) {
            return m116817a(((MenuAction) this.f128128a.get(i3)).title, i3 == 0, viewGroup.getContext(), new View.OnClickListener() { // from class: com.my.target.cc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f127967b.m116818a(i3, view2);
                }
            });
        }
    }

    public C17802g(Context context, List list, WeakReference weakReference) {
        super(context);
        this.f128127i = null;
        this.f128123e = new ArrayList(list);
        this.f128124f = weakReference;
        C17881ka c17881kaM117180e = C17881ka.m117180e(context);
        this.f128121c = c17881kaM117180e.m117183b(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
        this.f128122d = c17881kaM117180e.m117182a(0.5f);
        ListView listView = new ListView(context);
        this.f128119a = listView;
        listView.setDivider(null);
        addView(listView);
        View view = new View(context);
        this.f128120b = view;
        view.setBackgroundColor(-5131855);
        addView(view);
    }

    /* JADX INFO: renamed from: a */
    public final View m116808a(View.OnClickListener onClickListener, Context context) {
        ImageButton imageButton = new ImageButton(context);
        imageButton.setImageBitmap(AbstractC17803g0.m116821a(context));
        C17881ka.m117161a(imageButton, -1, -3158065);
        imageButton.setOnClickListener(onClickListener);
        return imageButton;
    }

    /* JADX INFO: renamed from: a */
    public void m116809a() {
        DialogC17870k dialogC17870k;
        WeakReference weakReference = this.f128126h;
        if (weakReference == null || (dialogC17870k = (DialogC17870k) weakReference.get()) == null) {
            return;
        }
        dialogC17870k.dismiss();
    }

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ void m116810a(MenuAction menuAction, View view) {
        Menu.Listener listener = (Menu.Listener) this.f128124f.get();
        if (listener == null) {
            AbstractC17864ja.m117087a("AdChoicesOptionsView: listener is null, can't call on action click.");
        } else {
            listener.onActionClick(menuAction);
        }
    }

    @Override // com.p346my.target.DialogC17870k.a
    /* JADX INFO: renamed from: a */
    public void mo116811a(DialogC17870k dialogC17870k, FrameLayout frameLayout) {
        frameLayout.addView(this, -1, -1);
        m116814c();
    }

    /* JADX INFO: renamed from: b */
    public void m116812b() {
        if (this.f128123e.size() == 0 || (this.f128123e.size() == 1 && ((MenuAction) this.f128123e.get(0)).style == 1)) {
            AbstractC17864ja.m117087a("AdChoicesOptionsView: there are no actions. Can't open dialog");
            return;
        }
        for (final MenuAction menuAction : this.f128123e) {
            if (menuAction.style != 0) {
                this.f128127i = menuAction;
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.my.target.bc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        this.f127906b.m116810a(menuAction, view);
                    }
                };
                View viewM116808a = m116808a(onClickListener, getContext());
                this.f128125g = viewM116808a;
                addView(viewM116808a);
                setOnClickListener(onClickListener);
                break;
            }
        }
        MenuAction menuAction2 = this.f128127i;
        if (menuAction2 != null) {
            this.f128123e.remove(menuAction2);
        }
        this.f128119a.setAdapter((ListAdapter) new a(this.f128123e, this.f128124f));
        try {
            DialogC17870k dialogC17870kM117096a = DialogC17870k.m117096a(this, getContext());
            this.f128126h = new WeakReference(dialogC17870kM117096a);
            dialogC17870kM117096a.show();
        } catch (Throwable th) {
            th.printStackTrace();
            AbstractC17864ja.m117088b("AdChoicesOptionsController: Unable to start adchoices dialog");
            mo116815q();
        }
    }

    @Override // com.p346my.target.DialogC17870k.a
    /* JADX INFO: renamed from: b */
    public void mo116813b(boolean z2) {
    }

    /* JADX INFO: renamed from: c */
    public void m116814c() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 512.0f, 0.0f);
        translateAnimation.setDuration(300L);
        translateAnimation.setFillAfter(true);
        this.f128119a.startAnimation(translateAnimation);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z2, int i3, int i4, int i5, int i6) {
        int iMax = Math.max((i5 - this.f128119a.getMeasuredWidth()) / 2, getPaddingLeft());
        View view = this.f128125g;
        if (view != null) {
            view.layout(iMax, (i6 - getPaddingBottom()) - this.f128125g.getMeasuredHeight(), this.f128125g.getMeasuredWidth() + iMax, i6 - getPaddingBottom());
        }
        this.f128120b.layout(iMax, this.f128125g.getTop() - this.f128120b.getMeasuredHeight(), this.f128120b.getMeasuredWidth() + iMax, this.f128125g.getTop());
        this.f128119a.layout(iMax, this.f128120b.getTop() - this.f128119a.getMeasuredHeight(), this.f128119a.getMeasuredWidth() + iMax, this.f128120b.getTop());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i4) {
        int size = View.MeasureSpec.getSize(i3);
        int size2 = View.MeasureSpec.getSize(i4);
        int iMin = (Math.min(size, this.f128121c) - getPaddingLeft()) - getPaddingRight();
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        View view = this.f128125g;
        if (view != null) {
            view.measure(iMakeMeasureSpec, paddingTop);
        }
        this.f128120b.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(this.f128122d, 1073741824));
        this.f128119a.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec((paddingTop - this.f128122d) - this.f128125g.getMeasuredHeight(), Integer.MIN_VALUE));
        setMeasuredDimension(size, size2);
    }

    @Override // com.p346my.target.DialogC17870k.a
    /* JADX INFO: renamed from: q */
    public void mo116815q() {
        MenuAction menuAction;
        WeakReference weakReference = this.f128126h;
        if (weakReference != null) {
            weakReference.clear();
            this.f128126h = null;
            Menu.Listener listener = (Menu.Listener) this.f128124f.get();
            if (listener == null || (menuAction = this.f128127i) == null) {
                return;
            }
            listener.onActionClick(menuAction);
        }
    }
}
