package com.mbridge.msdk.dycreator.binding;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.mbridge.msdk.dycreator.baseview.MBApkInfoView;
import com.mbridge.msdk.dycreator.baseview.MBFeedBack;
import com.mbridge.msdk.dycreator.baseview.MBLogoTextView;
import com.mbridge.msdk.dycreator.baseview.MBSplashClickView;
import com.mbridge.msdk.dycreator.baseview.MBSplashImageBgView;
import com.mbridge.msdk.dycreator.baseview.MBSplashPortView;
import com.mbridge.msdk.dycreator.baseview.MBSplashShakeView;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.binding.response.SplashResData;
import com.mbridge.msdk.dycreator.bridge.MBSplashData;
import com.mbridge.msdk.dycreator.bus.EventBus;
import com.mbridge.msdk.dycreator.listener.DyCountDownListenerWrapper;
import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.p239d.C16275a;
import com.mbridge.msdk.dycreator.p240e.C16279d;
import com.mbridge.msdk.dycreator.p241f.p242a.InterfaceC16284a;
import com.mbridge.msdk.dycreator.p243g.C16287c;
import com.mbridge.msdk.dycreator.p243g.C16288d;
import com.mbridge.msdk.dycreator.p243g.C16290f;
import com.mbridge.msdk.dycreator.p243g.C16292h;
import com.mbridge.msdk.dycreator.p243g.InterfaceC16286b;
import com.mbridge.msdk.dycreator.p243g.InterfaceC16289e;
import com.mbridge.msdk.dycreator.p243g.InterfaceC16291g;
import com.mbridge.msdk.dycreator.p243g.InterfaceC16293i;
import com.mbridge.msdk.dycreator.viewmodel.BaseViewModel;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16488ae;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.shake.AbstractC17064b;
import com.mbridge.msdk.shake.C17063a;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.binding.b */
/* JADX INFO: loaded from: classes.dex */
public final class C16269b {

    /* JADX INFO: renamed from: a */
    private static volatile C16269b f122487a;

    /* JADX INFO: renamed from: b */
    private C16288d f122488b = (C16288d) C16275a.m111824a().m111825a(C16275a.a.VIEW_OBSERVER);

    /* JADX INFO: renamed from: c */
    private C16287c f122489c = (C16287c) C16275a.m111824a().m111825a(C16275a.a.CLICK_OBSERVER);

    /* JADX INFO: renamed from: d */
    private C16290f f122490d = (C16290f) C16275a.m111824a().m111825a(C16275a.a.EFFECT_OBSERVER);

    /* JADX INFO: renamed from: e */
    private C16292h f122491e = (C16292h) C16275a.m111824a().m111825a(C16275a.a.REPORT_OBSERVER);

    /* JADX INFO: renamed from: f */
    private BaseViewModel f122492f;

    /* JADX INFO: renamed from: g */
    private AbstractC17064b f122493g;

    private C16269b() {
    }

    /* JADX INFO: renamed from: a */
    public static C16269b m111786a() {
        if (f122487a == null) {
            synchronized (C16269b.class) {
                try {
                    if (f122487a == null) {
                        f122487a = new C16269b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122487a;
    }

    /* JADX INFO: renamed from: a */
    private AbstractC17064b m111787a(final View view, final MBSplashData mBSplashData) {
        if (mBSplashData != null) {
            try {
                DyOption dyOption = mBSplashData.getDyOption();
                if (dyOption != null && dyOption.isShakeVisible() && this.f122493g == null) {
                    this.f122493g = new AbstractC17064b(dyOption.getShakeStrenght(), dyOption.getShakeTime() * 1000) { // from class: com.mbridge.msdk.dycreator.binding.b.7
                        @Override // com.mbridge.msdk.shake.AbstractC17064b
                        /* JADX INFO: renamed from: a */
                        public final void mo111803a() {
                            View view2 = view;
                            if (view2 != null) {
                                try {
                                    if (view2.getGlobalVisibleRect(new Rect())) {
                                        SplashResData splashResData = new SplashResData();
                                        mBSplashData.setClickType(4);
                                        splashResData.setBaseViewData(mBSplashData);
                                        splashResData.seteAction(EAction.DOWNLOAD);
                                        EventBus.getDefault().post(splashResData);
                                        C17063a.m114540a().m114542b(C16269b.this.f122493g);
                                    }
                                } catch (Exception e3) {
                                    C16489af.m112967b("MBDataBinding", e3.getMessage());
                                }
                            }
                        }
                    };
                }
            } catch (Exception e3) {
                C16489af.m112967b("MBDataBinding", e3.getMessage());
            }
        }
        return this.f122493g;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m111789a(C16269b c16269b, View view, Object obj) {
        if (view == null || obj == null || !(obj instanceof InterfaceC16284a)) {
            return;
        }
        view.setOnClickListener(new ViewOnClickListenerC16261a((InterfaceC16284a) obj));
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m111790a(C16269b c16269b, InterBase interBase, Object obj) {
        if (interBase == null || obj == null) {
            return;
        }
        String reportDes = interBase.getReportDes();
        if (TextUtils.isEmpty(reportDes)) {
            return;
        }
        try {
            if (!(obj instanceof InterfaceC16284a) || ((InterfaceC16284a) obj).getBindData() == null) {
                return;
            }
            interBase.setDynamicReport(reportDes, ((InterfaceC16284a) obj).getBindData());
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m111791b(C16269b c16269b, InterBase interBase, Object obj) {
        int countDownTime;
        final boolean z2;
        if (interBase == 0 || obj == null) {
            return;
        }
        String effectDes = interBase.getEffectDes();
        if (TextUtils.isEmpty(effectDes)) {
            return;
        }
        try {
            if (interBase instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) interBase;
                InterfaceC16284a interfaceC16284a = (InterfaceC16284a) obj;
                if (effectDes != null) {
                    if (effectDes.equals("wobble") && (viewGroup instanceof MBSplashShakeView)) {
                        if (interfaceC16284a.getEffectData().isShakeVisible()) {
                            if (c16269b.f122493g != null) {
                                C17063a.m114540a().m114542b(c16269b.f122493g);
                            }
                            C17063a.m114540a().m114541a(c16269b.m111787a(viewGroup, (MBSplashData) interfaceC16284a));
                        } else if (c16269b.f122493g != null) {
                            C17063a.m114540a().m114542b(c16269b.f122493g);
                        }
                    }
                    if (effectDes.equals("visible") && (viewGroup instanceof MBApkInfoView)) {
                        if (!interfaceC16284a.getEffectData().isApkInfoVisible()) {
                            viewGroup.setVisibility(8);
                        } else if (!(interfaceC16284a instanceof MBSplashData) || TextUtils.isEmpty(((MBSplashData) interfaceC16284a).getAppInfo())) {
                            viewGroup.setVisibility(4);
                        } else {
                            viewGroup.setVisibility(0);
                        }
                    }
                    effectDes.equals("anim");
                    return;
                }
                return;
            }
            if (interBase instanceof View) {
                final View view = (View) interBase;
                if (effectDes != null) {
                    InterfaceC16284a interfaceC16284a2 = (InterfaceC16284a) obj;
                    if (effectDes.equals("countdown") && (view instanceof TextView)) {
                        final String str = (String) ((TextView) view).getText();
                        final String strM112929t = C16485ab.m112929t(view.getContext());
                        DyOption effectData = interfaceC16284a2.getEffectData();
                        if (effectData != null) {
                            boolean zIsCanSkip = effectData.isCanSkip();
                            countDownTime = effectData.getCountDownTime();
                            z2 = zIsCanSkip;
                        } else {
                            countDownTime = 5;
                            z2 = false;
                        }
                        ((TextView) view).setText(C16279d.m111833a(z2, countDownTime, str, strM112929t));
                        ((InterfaceC16284a) obj).getEffectData().setDyCountDownListenerWrapper(new DyCountDownListenerWrapper() { // from class: com.mbridge.msdk.dycreator.binding.b.5
                            @Override // com.mbridge.msdk.dycreator.listener.DyCountDownListenerWrapper
                            public final void getCountDownValue(int i3) {
                                if (i3 != 0) {
                                    ((TextView) view).setText(C16279d.m111833a(z2, i3, str, strM112929t));
                                } else {
                                    SplashResData splashResData = new SplashResData();
                                    splashResData.seteAction(EAction.CLOSE);
                                    EventBus.getDefault().post(splashResData);
                                }
                            }
                        });
                    }
                    effectDes.equals("anim");
                    if (effectDes.equals("visible")) {
                        if (view instanceof MBFeedBack) {
                            if (C16320b.m112084a().m112102b()) {
                                view.setVisibility(0);
                            } else {
                                view.setVisibility(8);
                            }
                        }
                        if (!(view instanceof MBLogoTextView) || interfaceC16284a2.getEffectData() == null || interfaceC16284a2.getEffectData().isLogoVisible()) {
                            return;
                        }
                        ((MBLogoTextView) view).setCompoundDrawables(null, null, null, null);
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    static /* synthetic */ void m111792c(C16269b c16269b, InterBase interBase, Object obj) {
        if (interBase == 0 || obj == null) {
            return;
        }
        String bindDataDes = interBase.getBindDataDes();
        if (TextUtils.isEmpty(bindDataDes)) {
            return;
        }
        try {
            Object objM111832a = C16279d.m111832a(obj, bindDataDes);
            if (objM111832a == null) {
                return;
            }
            if (interBase instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) interBase;
                InterfaceC16284a interfaceC16284a = (InterfaceC16284a) obj;
                if (viewGroup instanceof MBSplashClickView) {
                    if (interfaceC16284a.getEffectData() == null || !interfaceC16284a.getEffectData().isClickButtonVisible() || interfaceC16284a.getEffectData().isShakeVisible()) {
                        viewGroup.setVisibility(8);
                    } else if (!TextUtils.isEmpty(objM111832a.toString())) {
                        viewGroup.setVisibility(0);
                        ((MBSplashClickView) viewGroup).initView(objM111832a.toString());
                    }
                }
                if (viewGroup instanceof MBSplashShakeView) {
                    if (interfaceC16284a.getEffectData() == null || !interfaceC16284a.getEffectData().isShakeVisible()) {
                        viewGroup.setVisibility(8);
                        return;
                    } else {
                        if (TextUtils.isEmpty(objM111832a.toString())) {
                            return;
                        }
                        viewGroup.setVisibility(0);
                        ((MBSplashShakeView) viewGroup).initView(objM111832a.toString());
                        return;
                    }
                }
                return;
            }
            if (interBase instanceof View) {
                final View view = (View) interBase;
                final InterfaceC16284a interfaceC16284a2 = (InterfaceC16284a) obj;
                try {
                    if (view instanceof TextView) {
                        try {
                            ((TextView) view).setText(String.valueOf(objM111832a).replace("\\n", "\n"));
                            return;
                        } catch (Exception e3) {
                            e3.printStackTrace();
                            return;
                        }
                    }
                    if (view instanceof ImageView) {
                        if (objM111832a instanceof Integer) {
                            ((ImageView) view).setImageResource(((Integer) objM111832a).intValue());
                        }
                        if (objM111832a instanceof String) {
                            C16404b.m112516a(C16315c.m112030m().m111984c()).m112518a(objM111832a.toString(), new InterfaceC16405c() { // from class: com.mbridge.msdk.dycreator.binding.b.6
                                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                                public final void onFailedLoad(String str, String str2) {
                                    View view2 = view;
                                    if (view2 != null) {
                                        ((ImageView) view2).setBackgroundColor(-7829368);
                                    }
                                }

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                                public final void onSuccessLoad(Bitmap bitmap, String str) {
                                    if (bitmap != null) {
                                        try {
                                            if (!bitmap.isRecycled()) {
                                                boolean z2 = bitmap.getWidth() > bitmap.getHeight();
                                                if ((interfaceC16284a2.getEffectData().getOrientation() == 1 ? view.getResources().getConfiguration().orientation : interfaceC16284a2.getEffectData().getOrientation()) == 1) {
                                                    if (z2) {
                                                        View view2 = view;
                                                        if (view2 instanceof MBSplashPortView) {
                                                            if (view2.getParent() != null) {
                                                                ((ViewGroup) view.getParent()).setVisibility(8);
                                                                return;
                                                            }
                                                            return;
                                                        } else if (view2 instanceof MBSplashImageBgView) {
                                                            view2.setVisibility(0);
                                                            Bitmap bitmapM112961a = C16488ae.m112961a(bitmap);
                                                            ((MBSplashImageBgView) view).setScaleType(ImageView.ScaleType.CENTER_CROP);
                                                            ((MBSplashImageBgView) view).setImageBitmap(bitmapM112961a);
                                                            return;
                                                        }
                                                    } else {
                                                        View view3 = view;
                                                        if (view3 instanceof MBSplashPortView) {
                                                            view3.setVisibility(0);
                                                            ((MBSplashPortView) view).setScaleType(ImageView.ScaleType.FIT_CENTER);
                                                            ((MBSplashPortView) view).setImageBitmap(bitmap);
                                                            return;
                                                        } else if (view3 instanceof MBSplashImageBgView) {
                                                            view3.setVisibility(8);
                                                            return;
                                                        } else if (view3 instanceof InterBase) {
                                                            String effectDes = ((InterBase) view3).getEffectDes();
                                                            ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                                                            if (viewGroup2 != null) {
                                                                C16279d.m111834a(effectDes, viewGroup2, true);
                                                            }
                                                        }
                                                    }
                                                } else if (z2) {
                                                    View view4 = view;
                                                    if (view4 instanceof MBSplashPortView) {
                                                        view4.setVisibility(0);
                                                        ((MBSplashPortView) view).setScaleType(ImageView.ScaleType.FIT_XY);
                                                        ((ImageView) view).setImageBitmap(bitmap);
                                                        return;
                                                    } else if (view4 instanceof MBSplashImageBgView) {
                                                        view4.setVisibility(8);
                                                        ((MBSplashImageBgView) view).setImageBitmap(C16488ae.m112961a(bitmap));
                                                        return;
                                                    } else if (view4 instanceof InterBase) {
                                                        String effectDes2 = ((InterBase) view4).getEffectDes();
                                                        ViewGroup viewGroup3 = (ViewGroup) view.getParent();
                                                        if (viewGroup3 != null) {
                                                            C16279d.m111834a(effectDes2, viewGroup3, true);
                                                        }
                                                    }
                                                } else {
                                                    View view5 = view;
                                                    if (view5 instanceof MBSplashPortView) {
                                                        view5.setVisibility(0);
                                                        ((MBSplashPortView) view).setImageBitmap(bitmap);
                                                        return;
                                                    } else {
                                                        if (view5 instanceof MBSplashImageBgView) {
                                                            view5.setVisibility(0);
                                                            Bitmap bitmapM112961a2 = C16488ae.m112961a(bitmap);
                                                            ((MBSplashImageBgView) view).setScaleType(ImageView.ScaleType.CENTER_CROP);
                                                            ((MBSplashImageBgView) view).setImageBitmap(bitmapM112961a2);
                                                            return;
                                                        }
                                                        if (view5 instanceof InterBase) {
                                                            String effectDes3 = ((InterBase) view5).getEffectDes();
                                                            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
                                                            if (viewGroup4 != null) {
                                                                C16279d.m111834a(effectDes3, viewGroup4, true);
                                                            }
                                                        }
                                                    }
                                                }
                                                ((ImageView) view).setImageBitmap(bitmap);
                                                return;
                                            }
                                        } catch (Exception e4) {
                                            C16489af.m112967b("MBDataBinding", e4.getMessage());
                                            return;
                                        }
                                    }
                                    ((ImageView) view).setBackgroundColor(-7829368);
                                }
                            });
                        }
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111793a(final View view) {
        InterfaceC16291g interfaceC16291g = new InterfaceC16291g() { // from class: com.mbridge.msdk.dycreator.binding.b.1
            @Override // com.mbridge.msdk.dycreator.p243g.InterfaceC16291g
            /* JADX INFO: renamed from: a */
            public final void mo111799a(Object obj) {
                try {
                    KeyEvent.Callback callback = view;
                    if (callback instanceof InterBase) {
                        C16269b.m111790a(C16269b.this, (InterBase) callback, obj);
                    }
                } catch (Exception e3) {
                    C16489af.m112967b("MBDataBinding", e3.getMessage());
                }
            }
        };
        int id = view.getId();
        C16292h c16292h = this.f122491e;
        if (c16292h != null) {
            c16292h.m111843a(interfaceC16291g, id);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111794a(BaseViewModel baseViewModel) {
        this.f122492f = baseViewModel;
        if (baseViewModel != null) {
            baseViewModel.setClickSubject(this.f122489c);
            this.f122492f.setConcreteSubject(this.f122488b);
            this.f122492f.setEffectSubject(this.f122490d);
            this.f122492f.setReportSubject(this.f122491e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m111795b() {
        try {
            C16287c c16287c = this.f122489c;
            if (c16287c != null) {
                c16287c.m111842a();
            }
            C16288d c16288d = this.f122488b;
            if (c16288d != null) {
                c16288d.m111842a();
            }
            C16290f c16290f = this.f122490d;
            if (c16290f != null) {
                c16290f.m111842a();
            }
            if (this.f122492f != null) {
                this.f122492f = null;
            }
            if (this.f122493g != null) {
                this.f122493g = null;
            }
            if (f122487a != null) {
                f122487a = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m111796b(final View view) {
        InterfaceC16289e interfaceC16289e = new InterfaceC16289e() { // from class: com.mbridge.msdk.dycreator.binding.b.2
            @Override // com.mbridge.msdk.dycreator.p243g.InterfaceC16289e
            /* JADX INFO: renamed from: a */
            public final void mo111800a(Object obj) {
                try {
                    KeyEvent.Callback callback = view;
                    if (callback instanceof InterBase) {
                        C16269b.m111791b(C16269b.this, (InterBase) callback, obj);
                    }
                } catch (Exception e3) {
                    C16489af.m112967b("MBDataBinding", e3.getMessage());
                }
            }
        };
        int id = view.getId();
        C16290f c16290f = this.f122490d;
        if (c16290f != null) {
            c16290f.m111843a(interfaceC16289e, id);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m111797c(final View view) {
        InterfaceC16293i interfaceC16293i = new InterfaceC16293i() { // from class: com.mbridge.msdk.dycreator.binding.b.3
            @Override // com.mbridge.msdk.dycreator.p243g.InterfaceC16293i
            /* JADX INFO: renamed from: a */
            public final void mo111801a(Object obj) {
                try {
                    KeyEvent.Callback callback = view;
                    if (callback instanceof InterBase) {
                        C16269b.m111792c(C16269b.this, (InterBase) callback, obj);
                    }
                } catch (Exception e3) {
                    C16489af.m112967b("MBDataBinding", e3.getMessage());
                }
            }
        };
        int id = view.getId();
        C16288d c16288d = this.f122488b;
        if (c16288d != null) {
            c16288d.m111843a(interfaceC16293i, id);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final void m111798d(final View view) {
        if (view != 0) {
            try {
                if (view instanceof InterBase) {
                    String actionDes = ((InterBase) view).getActionDes();
                    if (!TextUtils.isEmpty(actionDes)) {
                        if (actionDes.startsWith("click")) {
                            InterfaceC16286b interfaceC16286b = new InterfaceC16286b() { // from class: com.mbridge.msdk.dycreator.binding.b.4
                                @Override // com.mbridge.msdk.dycreator.p243g.InterfaceC16286b
                                /* JADX INFO: renamed from: a */
                                public final void mo111802a(Object obj) {
                                    if (obj == null) {
                                        return;
                                    }
                                    try {
                                        if (C16279d.m111835a(view, (InterfaceC16284a) obj)) {
                                            C16269b.m111789a(C16269b.this, view, obj);
                                        }
                                    } catch (Exception e3) {
                                        C16489af.m112967b("MBDataBinding", e3.getMessage());
                                    }
                                }
                            };
                            int id = view.getId();
                            C16287c c16287c = this.f122489c;
                            if (c16287c != null) {
                                c16287c.m111843a(interfaceC16286b, id);
                            }
                        } else if (!actionDes.equals("move") && !actionDes.equals("long_click")) {
                            actionDes.equals("wobble");
                        }
                    }
                }
            } catch (Exception e3) {
                C16489af.m112967b("MBDataBinding", e3.getMessage());
            }
        }
    }
}
