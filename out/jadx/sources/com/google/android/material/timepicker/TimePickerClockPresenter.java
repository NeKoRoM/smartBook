package com.google.android.material.timepicker;

import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R;
import com.json.C14332zm;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: loaded from: classes8.dex */
class TimePickerClockPresenter implements ClockHandView.OnRotateListener, TimePickerView.OnSelectionChange, TimePickerView.OnPeriodChangeListener, ClockHandView.OnActionUpListener, TimePickerPresenter {

    /* JADX INFO: renamed from: h */
    private static final String[] f85088h = {"12", "1", "2", "3", "4", CampaignEx.CLICKMODE_ON, "6", C14332zm.f104889e, "8", "9", "10", "11"};

    /* JADX INFO: renamed from: i */
    private static final String[] f85089i = {"00", "1", "2", "3", "4", CampaignEx.CLICKMODE_ON, "6", C14332zm.f104889e, "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};

    /* JADX INFO: renamed from: j */
    private static final String[] f85090j = {"00", CampaignEx.CLICKMODE_ON, "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    /* JADX INFO: renamed from: b */
    private final TimePickerView f85091b;

    /* JADX INFO: renamed from: c */
    private final TimeModel f85092c;

    /* JADX INFO: renamed from: d */
    private float f85093d;

    /* JADX INFO: renamed from: f */
    private float f85094f;

    /* JADX INFO: renamed from: g */
    private boolean f85095g = false;

    public TimePickerClockPresenter(TimePickerView timePickerView, TimeModel timeModel) {
        this.f85091b = timePickerView;
        this.f85092c = timeModel;
        m78624i();
    }

    /* JADX INFO: renamed from: g */
    private String[] m78614g() {
        return this.f85092c.f85083d == 1 ? f85089i : f85088h;
    }

    /* JADX INFO: renamed from: h */
    private int m78615h() {
        return (this.f85092c.m78605d() * 30) % 360;
    }

    /* JADX INFO: renamed from: j */
    private void m78616j(int i3, int i4) {
        TimeModel timeModel = this.f85092c;
        if (timeModel.f85085g == i4 && timeModel.f85084f == i3) {
            return;
        }
        this.f85091b.performHapticFeedback(4);
    }

    /* JADX INFO: renamed from: l */
    private void m78617l() {
        TimeModel timeModel = this.f85092c;
        int i3 = 1;
        if (timeModel.f85086h == 10 && timeModel.f85083d == 1 && timeModel.f85084f >= 12) {
            i3 = 2;
        }
        this.f85091b.m78659v(i3);
    }

    /* JADX INFO: renamed from: m */
    private void m78618m() {
        TimePickerView timePickerView = this.f85091b;
        TimeModel timeModel = this.f85092c;
        timePickerView.m78654I(timeModel.f85087i, timeModel.m78605d(), this.f85092c.f85085g);
    }

    /* JADX INFO: renamed from: n */
    private void m78619n() {
        m78620o(f85088h, "%d");
        m78620o(f85090j, "%02d");
    }

    /* JADX INFO: renamed from: o */
    private void m78620o(String[] strArr, String str) {
        for (int i3 = 0; i3 < strArr.length; i3++) {
            strArr[i3] = TimeModel.m78602b(this.f85091b.getResources(), strArr[i3], str);
        }
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    /* JADX INFO: renamed from: a */
    public void mo78621a() {
        this.f85091b.setVisibility(8);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OnActionUpListener
    /* JADX INFO: renamed from: b */
    public void mo78579b(float f3, boolean z2) {
        this.f85095g = true;
        TimeModel timeModel = this.f85092c;
        int i3 = timeModel.f85085g;
        int i4 = timeModel.f85084f;
        if (timeModel.f85086h == 10) {
            this.f85091b.m78660w(this.f85094f, false);
            AccessibilityManager accessibilityManager = (AccessibilityManager) ContextCompat.getSystemService(this.f85091b.getContext(), AccessibilityManager.class);
            if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
                m78625k(12, true);
            }
        } else {
            int iRound = Math.round(f3);
            if (!z2) {
                this.f85092c.m78609i(((iRound + 15) / 30) * 5);
                this.f85093d = this.f85092c.f85085g * 6;
            }
            this.f85091b.m78660w(this.f85093d, z2);
        }
        this.f85095g = false;
        m78618m();
        m78616j(i4, i3);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.OnPeriodChangeListener
    /* JADX INFO: renamed from: c */
    public void mo78622c(int i3) {
        this.f85092c.m78610j(i3);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.OnSelectionChange
    /* JADX INFO: renamed from: d */
    public void mo78623d(int i3) {
        m78625k(i3, true);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.OnRotateListener
    /* JADX INFO: renamed from: e */
    public void mo78555e(float f3, boolean z2) {
        if (this.f85095g) {
            return;
        }
        TimeModel timeModel = this.f85092c;
        int i3 = timeModel.f85084f;
        int i4 = timeModel.f85085g;
        int iRound = Math.round(f3);
        TimeModel timeModel2 = this.f85092c;
        if (timeModel2.f85086h == 12) {
            timeModel2.m78609i((iRound + 3) / 6);
            this.f85093d = (float) Math.floor(this.f85092c.f85085g * 6);
        } else {
            int i5 = (iRound + 15) / 30;
            if (timeModel2.f85083d == 1) {
                i5 %= 12;
                if (this.f85091b.m78656r() == 2) {
                    i5 += 12;
                }
            }
            this.f85092c.m78608h(i5);
            this.f85094f = m78615h();
        }
        if (z2) {
            return;
        }
        m78618m();
        m78616j(i3, i4);
    }

    /* JADX INFO: renamed from: i */
    public void m78624i() {
        if (this.f85092c.f85083d == 0) {
            this.f85091b.m78653G();
        }
        this.f85091b.m78655q(this);
        this.f85091b.m78651C(this);
        this.f85091b.m78650B(this);
        this.f85091b.m78663z(this);
        m78619n();
        invalidate();
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void invalidate() {
        this.f85094f = m78615h();
        TimeModel timeModel = this.f85092c;
        this.f85093d = timeModel.f85085g * 6;
        m78625k(timeModel.f85086h, false);
        m78618m();
    }

    /* JADX INFO: renamed from: k */
    void m78625k(int i3, boolean z2) {
        boolean z3 = i3 == 12;
        this.f85091b.m78658u(z3);
        this.f85092c.f85086h = i3;
        this.f85091b.m78652E(z3 ? f85090j : m78614g(), z3 ? R.string.f81549n : this.f85092c.m78604c());
        m78617l();
        this.f85091b.m78660w(z3 ? this.f85093d : this.f85094f, z2);
        this.f85091b.m78657t(i3);
        this.f85091b.m78662y(new ClickActionDelegate(this.f85091b.getContext(), R.string.f81546k) { // from class: com.google.android.material.timepicker.TimePickerClockPresenter.1
            @Override // com.google.android.material.timepicker.ClickActionDelegate, androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m28390t0(view.getResources().getString(TimePickerClockPresenter.this.f85092c.m78604c(), String.valueOf(TimePickerClockPresenter.this.f85092c.m78605d())));
            }
        });
        this.f85091b.m78661x(new ClickActionDelegate(this.f85091b.getContext(), R.string.f81548m) { // from class: com.google.android.material.timepicker.TimePickerClockPresenter.2
            @Override // com.google.android.material.timepicker.ClickActionDelegate, androidx.core.view.AccessibilityDelegateCompat
            /* JADX INFO: renamed from: g */
            public void mo20895g(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.mo20895g(view, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.m28390t0(view.getResources().getString(R.string.f81549n, String.valueOf(TimePickerClockPresenter.this.f85092c.f85085g)));
            }
        });
    }

    @Override // com.google.android.material.timepicker.TimePickerPresenter
    public void show() {
        this.f85091b.setVisibility(0);
    }
}
