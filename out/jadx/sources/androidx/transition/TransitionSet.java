package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes12.dex */
public class TransitionSet extends Transition {

    /* JADX INFO: renamed from: U */
    int f47869U;

    /* JADX INFO: renamed from: S */
    ArrayList f47867S = new ArrayList();

    /* JADX INFO: renamed from: T */
    private boolean f47868T = true;

    /* JADX INFO: renamed from: V */
    boolean f47870V = false;

    /* JADX INFO: renamed from: W */
    private int f47871W = 0;

    /* JADX INFO: loaded from: classes.dex */
    static class TransitionSetListener extends TransitionListenerAdapter {

        /* JADX INFO: renamed from: a */
        TransitionSet f47875a;

        TransitionSetListener(TransitionSet transitionSet) {
            this.f47875a = transitionSet;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: c */
        public void mo40864c(Transition transition) {
            TransitionSet transitionSet = this.f47875a;
            if (transitionSet.f47870V) {
                return;
            }
            transitionSet.m41021q0();
            this.f47875a.f47870V = true;
        }

        @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
        /* JADX INFO: renamed from: f */
        public void mo40867f(Transition transition) {
            TransitionSet transitionSet = this.f47875a;
            int i3 = transitionSet.f47869U - 1;
            transitionSet.f47869U = i3;
            if (i3 == 0) {
                transitionSet.f47870V = false;
                transitionSet.m41024s();
            }
            transition.mo41004d0(this);
        }
    }

    /* JADX INFO: renamed from: G0 */
    private void m41051G0() {
        TransitionSetListener transitionSetListener = new TransitionSetListener(this);
        Iterator it = this.f47867S.iterator();
        while (it.hasNext()) {
            ((Transition) it.next()).mo40998a(transitionSetListener);
        }
        this.f47869U = this.f47867S.size();
    }

    /* JADX INFO: renamed from: w0 */
    private void m41052w0(Transition transition) {
        this.f47867S.add(transition);
        transition.f47830t = this;
    }

    /* JADX INFO: renamed from: z0 */
    private int m41053z0(long j3) {
        for (int i3 = 1; i3 < this.f47867S.size(); i3++) {
            if (((Transition) this.f47867S.get(i3)).f47812N > j3) {
                return i3 - 1;
            }
        }
        return this.f47867S.size() - 1;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo41004d0(Transition.TransitionListener transitionListener) {
        return (TransitionSet) super.mo41004d0(transitionListener);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo41005e0(View view) {
        for (int i3 = 0; i3 < this.f47867S.size(); i3++) {
            ((Transition) this.f47867S.get(i3)).mo41005e0(view);
        }
        return (TransitionSet) super.mo41005e0(view);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo41011k0(long j3) {
        ArrayList arrayList;
        super.mo41011k0(j3);
        if (this.f47815d >= 0 && (arrayList = this.f47867S) != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((Transition) this.f47867S.get(i3)).mo41011k0(j3);
            }
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo41014m0(TimeInterpolator timeInterpolator) {
        this.f47871W |= 1;
        ArrayList arrayList = this.f47867S;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((Transition) this.f47867S.get(i3)).mo41014m0(timeInterpolator);
            }
        }
        return (TransitionSet) super.mo41014m0(timeInterpolator);
    }

    /* JADX INFO: renamed from: E0 */
    public TransitionSet m41058E0(int i3) {
        if (i3 == 0) {
            this.f47868T = true;
        } else {
            if (i3 != 1) {
                throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i3);
            }
            this.f47868T = false;
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo41020p0(long j3) {
        return (TransitionSet) super.mo41020p0(j3);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: P */
    boolean mo40994P() {
        for (int i3 = 0; i3 < this.f47867S.size(); i3++) {
            if (((Transition) this.f47867S.get(i3)).mo40994P()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: a0 */
    public void mo40999a0(View view) {
        super.mo40999a0(view);
        int size = this.f47867S.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((Transition) this.f47867S.get(i3)).mo40999a0(view);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: c0 */
    void mo41003c0() {
        this.f47810L = 0L;
        TransitionListenerAdapter transitionListenerAdapter = new TransitionListenerAdapter() { // from class: androidx.transition.TransitionSet.2
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            /* JADX INFO: renamed from: g */
            public void mo40868g(Transition transition) {
                TransitionSet.this.f47867S.remove(transition);
                if (TransitionSet.this.mo40994P()) {
                    return;
                }
                TransitionSet.this.m40997Z(Transition.TransitionNotification.f47855c, false);
                TransitionSet transitionSet = TransitionSet.this;
                transitionSet.f47802D = true;
                transitionSet.m40997Z(Transition.TransitionNotification.f47854b, false);
            }
        };
        for (int i3 = 0; i3 < this.f47867S.size(); i3++) {
            Transition transition = (Transition) this.f47867S.get(i3);
            transition.mo40998a(transitionListenerAdapter);
            transition.mo41003c0();
            long jM40992M = transition.m40992M();
            if (this.f47868T) {
                this.f47810L = Math.max(this.f47810L, jM40992M);
            } else {
                long j3 = this.f47810L;
                transition.f47812N = j3;
                this.f47810L = j3 + jM40992M;
            }
        }
    }

    @Override // androidx.transition.Transition
    protected void cancel() {
        super.cancel();
        int size = this.f47867S.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((Transition) this.f47867S.get(i3)).cancel();
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: f0 */
    public void mo41007f0(View view) {
        super.mo41007f0(view);
        int size = this.f47867S.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((Transition) this.f47867S.get(i3)).mo41007f0(view);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: h */
    public void mo40850h(TransitionValues transitionValues) {
        if (m40996R(transitionValues.f47881b)) {
            for (Transition transition : this.f47867S) {
                if (transition.m40996R(transitionValues.f47881b)) {
                    transition.mo40850h(transitionValues);
                    transitionValues.f47882c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: h0 */
    protected void mo41008h0() {
        if (this.f47867S.isEmpty()) {
            m41021q0();
            m41024s();
            return;
        }
        m41051G0();
        if (this.f47868T) {
            Iterator it = this.f47867S.iterator();
            while (it.hasNext()) {
                ((Transition) it.next()).mo41008h0();
            }
            return;
        }
        for (int i3 = 1; i3 < this.f47867S.size(); i3++) {
            Transition transition = (Transition) this.f47867S.get(i3 - 1);
            final Transition transition2 = (Transition) this.f47867S.get(i3);
            transition.mo40998a(new TransitionListenerAdapter() { // from class: androidx.transition.TransitionSet.1
                @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
                /* JADX INFO: renamed from: f */
                public void mo40867f(Transition transition3) {
                    transition2.mo41008h0();
                    transition3.mo41004d0(this);
                }
            });
        }
        Transition transition3 = (Transition) this.f47867S.get(0);
        if (transition3 != null) {
            transition3.mo41008h0();
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: i0 */
    void mo41009i0(boolean z2) {
        super.mo41009i0(z2);
        int size = this.f47867S.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((Transition) this.f47867S.get(i3)).mo41009i0(z2);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: j0 */
    void mo41010j0(long j3, long j4) {
        long jM40992M = m40992M();
        long j5 = 0;
        if (this.f47830t != null) {
            if (j3 < 0 && j4 < 0) {
                return;
            }
            if (j3 > jM40992M && j4 > jM40992M) {
                return;
            }
        }
        boolean z2 = j3 < j4;
        if ((j3 >= 0 && j4 < 0) || (j3 <= jM40992M && j4 > jM40992M)) {
            this.f47802D = false;
            m40997Z(Transition.TransitionNotification.f47853a, z2);
        }
        if (this.f47868T) {
            for (int i3 = 0; i3 < this.f47867S.size(); i3++) {
                ((Transition) this.f47867S.get(i3)).mo41010j0(j3, j4);
            }
        } else {
            int iM41053z0 = m41053z0(j4);
            if (j3 >= j4) {
                while (iM41053z0 < this.f47867S.size()) {
                    Transition transition = (Transition) this.f47867S.get(iM41053z0);
                    long j6 = transition.f47812N;
                    long j7 = j3 - j6;
                    if (j7 < j5) {
                        break;
                    }
                    transition.mo41010j0(j7, j4 - j6);
                    iM41053z0++;
                    j5 = 0;
                }
            } else {
                while (iM41053z0 >= 0) {
                    Transition transition2 = (Transition) this.f47867S.get(iM41053z0);
                    long j8 = transition2.f47812N;
                    long j9 = j3 - j8;
                    transition2.mo41010j0(j9, j4 - j8);
                    if (j9 >= 0) {
                        break;
                    } else {
                        iM41053z0--;
                    }
                }
            }
        }
        if (this.f47830t != null) {
            if ((j3 <= jM40992M || j4 > jM40992M) && (j3 >= 0 || j4 < 0)) {
                return;
            }
            if (j3 > jM40992M) {
                this.f47802D = true;
            }
            m40997Z(Transition.TransitionNotification.f47854b, z2);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: l */
    void mo41012l(TransitionValues transitionValues) {
        super.mo41012l(transitionValues);
        int size = this.f47867S.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((Transition) this.f47867S.get(i3)).mo41012l(transitionValues);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: l0 */
    public void mo41013l0(Transition.EpicenterCallback epicenterCallback) {
        super.mo41013l0(epicenterCallback);
        this.f47871W |= 8;
        int size = this.f47867S.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((Transition) this.f47867S.get(i3)).mo41013l0(epicenterCallback);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: m */
    public void mo40851m(TransitionValues transitionValues) {
        if (m40996R(transitionValues.f47881b)) {
            for (Transition transition : this.f47867S) {
                if (transition.m40996R(transitionValues.f47881b)) {
                    transition.mo40851m(transitionValues);
                    transitionValues.f47882c.add(transition);
                }
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: n0 */
    public void mo41016n0(PathMotion pathMotion) {
        super.mo41016n0(pathMotion);
        this.f47871W |= 4;
        if (this.f47867S != null) {
            for (int i3 = 0; i3 < this.f47867S.size(); i3++) {
                ((Transition) this.f47867S.get(i3)).mo41016n0(pathMotion);
            }
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: o0 */
    public void mo41018o0(TransitionPropagation transitionPropagation) {
        super.mo41018o0(transitionPropagation);
        this.f47871W |= 2;
        int size = this.f47867S.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((Transition) this.f47867S.get(i3)).mo41018o0(transitionPropagation);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: p */
    public Transition clone() {
        TransitionSet transitionSet = (TransitionSet) super.clone();
        transitionSet.f47867S = new ArrayList();
        int size = this.f47867S.size();
        for (int i3 = 0; i3 < size; i3++) {
            transitionSet.m41052w0(((Transition) this.f47867S.get(i3)).clone());
        }
        return transitionSet;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: r */
    void mo41022r(ViewGroup viewGroup, TransitionValuesMaps transitionValuesMaps, TransitionValuesMaps transitionValuesMaps2, ArrayList arrayList, ArrayList arrayList2) {
        long jM40987H = m40987H();
        int size = this.f47867S.size();
        for (int i3 = 0; i3 < size; i3++) {
            Transition transition = (Transition) this.f47867S.get(i3);
            if (jM40987H > 0 && (this.f47868T || i3 == 0)) {
                long jM40987H2 = transition.m40987H();
                if (jM40987H2 > 0) {
                    transition.mo41020p0(jM40987H2 + jM40987H);
                } else {
                    transition.mo41020p0(jM40987H);
                }
            }
            transition.mo41022r(viewGroup, transitionValuesMaps, transitionValuesMaps2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: r0 */
    String mo41023r0(String str) {
        String strMo41023r0 = super.mo41023r0(str);
        for (int i3 = 0; i3 < this.f47867S.size(); i3++) {
            StringBuilder sb = new StringBuilder();
            sb.append(strMo41023r0);
            sb.append("\n");
            sb.append(((Transition) this.f47867S.get(i3)).mo41023r0(str + "  "));
            strMo41023r0 = sb.toString();
        }
        return strMo41023r0;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo40998a(Transition.TransitionListener transitionListener) {
        return (TransitionSet) super.mo40998a(transitionListener);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo41000b(int i3) {
        for (int i4 = 0; i4 < this.f47867S.size(); i4++) {
            ((Transition) this.f47867S.get(i4)).mo41000b(i3);
        }
        return (TransitionSet) super.mo41000b(i3);
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public TransitionSet mo41002c(View view) {
        for (int i3 = 0; i3 < this.f47867S.size(); i3++) {
            ((Transition) this.f47867S.get(i3)).mo41002c(view);
        }
        return (TransitionSet) super.mo41002c(view);
    }

    /* JADX INFO: renamed from: v0 */
    public TransitionSet m41063v0(Transition transition) {
        m41052w0(transition);
        long j3 = this.f47815d;
        if (j3 >= 0) {
            transition.mo41011k0(j3);
        }
        if ((this.f47871W & 1) != 0) {
            transition.mo41014m0(m40981A());
        }
        if ((this.f47871W & 2) != 0) {
            transition.mo41018o0(m40985E());
        }
        if ((this.f47871W & 4) != 0) {
            transition.mo41016n0(m40984D());
        }
        if ((this.f47871W & 8) != 0) {
            transition.mo41013l0(m41030z());
        }
        return this;
    }

    @Override // androidx.transition.Transition
    /* JADX INFO: renamed from: w */
    void mo41027w(ViewGroup viewGroup) {
        super.mo41027w(viewGroup);
        int size = this.f47867S.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((Transition) this.f47867S.get(i3)).mo41027w(viewGroup);
        }
    }

    /* JADX INFO: renamed from: x0 */
    public Transition m41064x0(int i3) {
        if (i3 < 0 || i3 >= this.f47867S.size()) {
            return null;
        }
        return (Transition) this.f47867S.get(i3);
    }

    /* JADX INFO: renamed from: y0 */
    public int m41065y0() {
        return this.f47867S.size();
    }
}
