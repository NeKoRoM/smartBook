package androidx.constraintlayout.core.state.helpers;

import androidx.constraintlayout.core.state.HelperReference;
import androidx.constraintlayout.core.state.State;
import java.util.HashMap;

/* JADX INFO: loaded from: classes12.dex */
public class ChainReference extends HelperReference {

    /* JADX INFO: renamed from: q0 */
    protected float f32881q0;

    /* JADX INFO: renamed from: r0 */
    protected HashMap f32882r0;

    /* JADX INFO: renamed from: s0 */
    protected HashMap f32883s0;

    /* JADX INFO: renamed from: t0 */
    protected HashMap f32884t0;

    /* JADX INFO: renamed from: u0 */
    private HashMap f32885u0;

    /* JADX INFO: renamed from: v0 */
    private HashMap f32886v0;

    /* JADX INFO: renamed from: w0 */
    protected State.Chain f32887w0;

    public ChainReference(State state, State.Helper helper) {
        super(state, helper);
        this.f32881q0 = 0.5f;
        this.f32882r0 = new HashMap();
        this.f32883s0 = new HashMap();
        this.f32884t0 = new HashMap();
        this.f32887w0 = State.Chain.SPREAD;
    }

    /* JADX INFO: renamed from: A0 */
    float m25085A0(String str) {
        HashMap map = this.f32885u0;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return ((Float) this.f32885u0.get(str)).floatValue();
    }

    /* JADX INFO: renamed from: B0 */
    protected float m25086B0(String str) {
        if (this.f32883s0.containsKey(str)) {
            return ((Float) this.f32883s0.get(str)).floatValue();
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: C0 */
    protected float m25087C0(String str) {
        if (this.f32882r0.containsKey(str)) {
            return ((Float) this.f32882r0.get(str)).floatValue();
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: D0 */
    public ChainReference m25088D0(State.Chain chain) {
        this.f32887w0 = chain;
        return this;
    }

    /* JADX INFO: renamed from: w0 */
    public void m25089w0(Object obj, float f3, float f4, float f5, float f6, float f7) {
        super.m24941s0(obj);
        String string = obj.toString();
        if (!Float.isNaN(f3)) {
            this.f32882r0.put(string, Float.valueOf(f3));
        }
        if (!Float.isNaN(f4)) {
            this.f32883s0.put(string, Float.valueOf(f4));
        }
        if (!Float.isNaN(f5)) {
            this.f32884t0.put(string, Float.valueOf(f5));
        }
        if (!Float.isNaN(f6)) {
            if (this.f32885u0 == null) {
                this.f32885u0 = new HashMap();
            }
            this.f32885u0.put(string, Float.valueOf(f6));
        }
        if (Float.isNaN(f7)) {
            return;
        }
        if (this.f32886v0 == null) {
            this.f32886v0 = new HashMap();
        }
        this.f32886v0.put(string, Float.valueOf(f7));
    }

    /* JADX INFO: renamed from: x0 */
    public ChainReference m25090x0(float f3) {
        this.f32881q0 = f3;
        return this;
    }

    /* JADX INFO: renamed from: y0 */
    float m25091y0(String str) {
        HashMap map = this.f32886v0;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return ((Float) this.f32886v0.get(str)).floatValue();
    }

    /* JADX INFO: renamed from: z0 */
    protected float m25092z0(String str) {
        if (this.f32884t0.containsKey(str)) {
            return ((Float) this.f32884t0.get(str)).floatValue();
        }
        return 0.0f;
    }
}
