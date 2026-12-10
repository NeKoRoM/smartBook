package com.google.android.exoplayer2.p198ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionOverride;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class TrackSelectionView extends LinearLayout {

    /* JADX INFO: renamed from: b */
    private final int f79916b;

    /* JADX INFO: renamed from: c */
    private final LayoutInflater f79917c;

    /* JADX INFO: renamed from: d */
    private final CheckedTextView f79918d;

    /* JADX INFO: renamed from: f */
    private final CheckedTextView f79919f;

    /* JADX INFO: renamed from: g */
    private final ComponentListener f79920g;

    /* JADX INFO: renamed from: h */
    private final List f79921h;

    /* JADX INFO: renamed from: i */
    private final Map f79922i;

    /* JADX INFO: renamed from: j */
    private boolean f79923j;

    /* JADX INFO: renamed from: k */
    private boolean f79924k;

    /* JADX INFO: renamed from: l */
    private TrackNameProvider f79925l;

    /* JADX INFO: renamed from: m */
    private CheckedTextView[][] f79926m;

    /* JADX INFO: renamed from: n */
    private boolean f79927n;

    /* JADX INFO: renamed from: o */
    private Comparator f79928o;

    /* JADX INFO: renamed from: p */
    private TrackSelectionListener f79929p;

    private class ComponentListener implements View.OnClickListener {
        private ComponentListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TrackSelectionView.this.m73186c(view);
        }
    }

    private static final class TrackInfo {

        /* JADX INFO: renamed from: a */
        public final Tracks.Group f79931a;

        /* JADX INFO: renamed from: b */
        public final int f79932b;

        public TrackInfo(Tracks.Group group, int i3) {
            this.f79931a = group;
            this.f79932b = i3;
        }

        /* JADX INFO: renamed from: a */
        public Format m73194a() {
            return this.f79931a.m68306c(this.f79932b);
        }
    }

    public interface TrackSelectionListener {
        /* JADX INFO: renamed from: a */
        void m73195a(boolean z2, Map map);
    }

    public TrackSelectionView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TrackSelectionView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        this.f79916b = resourceId;
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.f79917c = layoutInflaterFrom;
        ComponentListener componentListener = new ComponentListener();
        this.f79920g = componentListener;
        this.f79925l = new DefaultTrackNameProvider(getResources());
        this.f79921h = new ArrayList();
        this.f79922i = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f79918d = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(R.string.f79683n);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(componentListener);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(layoutInflaterFrom.inflate(R.layout.f79665a, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) layoutInflaterFrom.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f79919f = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(R.string.f79682m);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(componentListener);
        addView(checkedTextView2);
    }

    /* JADX INFO: renamed from: b */
    public static Map m73185b(Map map, List list, boolean z2) {
        HashMap map2 = new HashMap();
        for (int i3 = 0; i3 < list.size(); i3++) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) map.get(((Tracks.Group) list.get(i3)).m68305b());
            if (trackSelectionOverride != null && (z2 || map2.isEmpty())) {
                map2.put(trackSelectionOverride.f79385b, trackSelectionOverride);
            }
        }
        return map2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m73186c(View view) {
        if (view == this.f79918d) {
            m73188e();
        } else if (view == this.f79919f) {
            m73187d();
        } else {
            m73189f(view);
        }
        m73192i();
        TrackSelectionListener trackSelectionListener = this.f79929p;
        if (trackSelectionListener != null) {
            trackSelectionListener.m73195a(getIsDisabled(), getOverrides());
        }
    }

    /* JADX INFO: renamed from: d */
    private void m73187d() {
        this.f79927n = false;
        this.f79922i.clear();
    }

    /* JADX INFO: renamed from: e */
    private void m73188e() {
        this.f79927n = true;
        this.f79922i.clear();
    }

    /* JADX INFO: renamed from: f */
    private void m73189f(View view) {
        this.f79927n = false;
        TrackInfo trackInfo = (TrackInfo) Assertions.m73586e(view.getTag());
        TrackGroup trackGroupM68305b = trackInfo.f79931a.m68305b();
        int i3 = trackInfo.f79932b;
        TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) this.f79922i.get(trackGroupM68305b);
        if (trackSelectionOverride == null) {
            if (!this.f79924k && this.f79922i.size() > 0) {
                this.f79922i.clear();
            }
            this.f79922i.put(trackGroupM68305b, new TrackSelectionOverride(trackGroupM68305b, ImmutableList.m80194A(Integer.valueOf(i3))));
            return;
        }
        ArrayList arrayList = new ArrayList(trackSelectionOverride.f79386c);
        boolean zIsChecked = ((CheckedTextView) view).isChecked();
        boolean zM73190g = m73190g(trackInfo.f79931a);
        boolean z2 = zM73190g || m73191h();
        if (zIsChecked && z2) {
            arrayList.remove(Integer.valueOf(i3));
            if (arrayList.isEmpty()) {
                this.f79922i.remove(trackGroupM68305b);
                return;
            } else {
                this.f79922i.put(trackGroupM68305b, new TrackSelectionOverride(trackGroupM68305b, arrayList));
                return;
            }
        }
        if (zIsChecked) {
            return;
        }
        if (!zM73190g) {
            this.f79922i.put(trackGroupM68305b, new TrackSelectionOverride(trackGroupM68305b, ImmutableList.m80194A(Integer.valueOf(i3))));
        } else {
            arrayList.add(Integer.valueOf(i3));
            this.f79922i.put(trackGroupM68305b, new TrackSelectionOverride(trackGroupM68305b, arrayList));
        }
    }

    /* JADX INFO: renamed from: g */
    private boolean m73190g(Tracks.Group group) {
        return this.f79923j && group.m68309f();
    }

    /* JADX INFO: renamed from: h */
    private boolean m73191h() {
        return this.f79924k && this.f79921h.size() > 1;
    }

    /* JADX INFO: renamed from: i */
    private void m73192i() {
        this.f79918d.setChecked(this.f79927n);
        this.f79919f.setChecked(!this.f79927n && this.f79922i.size() == 0);
        for (int i3 = 0; i3 < this.f79926m.length; i3++) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) this.f79922i.get(((Tracks.Group) this.f79921h.get(i3)).m68305b());
            int i4 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f79926m[i3];
                if (i4 < checkedTextViewArr.length) {
                    if (trackSelectionOverride != null) {
                        this.f79926m[i3][i4].setChecked(trackSelectionOverride.f79386c.contains(Integer.valueOf(((TrackInfo) Assertions.m73586e(checkedTextViewArr[i4].getTag())).f79932b)));
                    } else {
                        checkedTextViewArr[i4].setChecked(false);
                    }
                    i4++;
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m73193j() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        if (this.f79921h.isEmpty()) {
            this.f79918d.setEnabled(false);
            this.f79919f.setEnabled(false);
            return;
        }
        this.f79918d.setEnabled(true);
        this.f79919f.setEnabled(true);
        this.f79926m = new CheckedTextView[this.f79921h.size()][];
        boolean zM73191h = m73191h();
        for (int i3 = 0; i3 < this.f79921h.size(); i3++) {
            Tracks.Group group = (Tracks.Group) this.f79921h.get(i3);
            boolean zM73190g = m73190g(group);
            CheckedTextView[][] checkedTextViewArr = this.f79926m;
            int i4 = group.f74286b;
            checkedTextViewArr[i3] = new CheckedTextView[i4];
            TrackInfo[] trackInfoArr = new TrackInfo[i4];
            for (int i5 = 0; i5 < group.f74286b; i5++) {
                trackInfoArr[i5] = new TrackInfo(group, i5);
            }
            Comparator comparator = this.f79928o;
            if (comparator != null) {
                Arrays.sort(trackInfoArr, comparator);
            }
            for (int i6 = 0; i6 < i4; i6++) {
                if (i6 == 0) {
                    addView(this.f79917c.inflate(R.layout.f79665a, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView = (CheckedTextView) this.f79917c.inflate((zM73190g || zM73191h) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView.setBackgroundResource(this.f79916b);
                checkedTextView.setText(this.f79925l.mo72892a(trackInfoArr[i6].m73194a()));
                checkedTextView.setTag(trackInfoArr[i6]);
                if (group.m68313j(i6)) {
                    checkedTextView.setFocusable(true);
                    checkedTextView.setOnClickListener(this.f79920g);
                } else {
                    checkedTextView.setFocusable(false);
                    checkedTextView.setEnabled(false);
                }
                this.f79926m[i3][i6] = checkedTextView;
                addView(checkedTextView);
            }
        }
        m73192i();
    }

    public boolean getIsDisabled() {
        return this.f79927n;
    }

    public Map<TrackGroup, TrackSelectionOverride> getOverrides() {
        return this.f79922i;
    }

    public void setAllowAdaptiveSelections(boolean z2) {
        if (this.f79923j != z2) {
            this.f79923j = z2;
            m73193j();
        }
    }

    public void setAllowMultipleOverrides(boolean z2) {
        if (this.f79924k != z2) {
            this.f79924k = z2;
            if (!z2 && this.f79922i.size() > 1) {
                Map mapM73185b = m73185b(this.f79922i, this.f79921h, false);
                this.f79922i.clear();
                this.f79922i.putAll(mapM73185b);
            }
            m73193j();
        }
    }

    public void setShowDisableOption(boolean z2) {
        this.f79918d.setVisibility(z2 ? 0 : 8);
    }

    public void setTrackNameProvider(TrackNameProvider trackNameProvider) {
        this.f79925l = (TrackNameProvider) Assertions.m73586e(trackNameProvider);
        m73193j();
    }
}
