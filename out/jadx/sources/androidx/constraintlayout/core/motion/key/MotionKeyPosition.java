package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.AbstractC1903d;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes13.dex */
public class MotionKeyPosition extends MotionKey {

    /* JADX INFO: renamed from: g */
    public int f32346g;

    /* JADX INFO: renamed from: h */
    public String f32347h;

    /* JADX INFO: renamed from: i */
    public int f32348i;

    /* JADX INFO: renamed from: j */
    public int f32349j;

    /* JADX INFO: renamed from: k */
    public float f32350k;

    /* JADX INFO: renamed from: l */
    public float f32351l;

    /* JADX INFO: renamed from: m */
    public float f32352m;

    /* JADX INFO: renamed from: n */
    public float f32353n;

    /* JADX INFO: renamed from: o */
    public float f32354o;

    /* JADX INFO: renamed from: p */
    public float f32355p;

    /* JADX INFO: renamed from: q */
    public int f32356q;

    /* JADX INFO: renamed from: r */
    private float f32357r;

    /* JADX INFO: renamed from: s */
    private float f32358s;

    public MotionKeyPosition() {
        int i3 = MotionKey.f32304f;
        this.f32346g = i3;
        this.f32347h = null;
        this.f32348i = i3;
        this.f32349j = 0;
        this.f32350k = Float.NaN;
        this.f32351l = Float.NaN;
        this.f32352m = Float.NaN;
        this.f32353n = Float.NaN;
        this.f32354o = Float.NaN;
        this.f32355p = Float.NaN;
        this.f32356q = 0;
        this.f32357r = Float.NaN;
        this.f32358s = Float.NaN;
        this.f32308d = 2;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: a */
    public boolean mo24530a(int i3, int i4) {
        if (i3 == 100) {
            this.f32305a = i4;
            return true;
        }
        if (i3 == 508) {
            this.f32346g = i4;
            return true;
        }
        if (i3 != 510) {
            return super.mo24530a(i3, i4);
        }
        this.f32356q = i4;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: b */
    public boolean mo24531b(int i3, float f3) {
        switch (i3) {
            case PglCryptUtils.COMPRESS_FAILED /* 503 */:
                this.f32350k = f3;
                return true;
            case PglCryptUtils.BASE64_FAILED /* 504 */:
                this.f32351l = f3;
                return true;
            case 505:
                this.f32350k = f3;
                this.f32351l = f3;
                return true;
            case 506:
                this.f32352m = f3;
                return true;
            case 507:
                this.f32353n = f3;
                return true;
            default:
                return super.mo24531b(i3, f3);
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: d */
    public boolean mo24533d(int i3, String str) {
        if (i3 != 501) {
            return super.mo24533d(i3, str);
        }
        this.f32347h = str.toString();
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: e */
    public int mo24534e(String str) {
        return AbstractC1903d.m24748a(str);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: f */
    public void mo24615f(HashMap map) {
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: g */
    public MotionKey clone() {
        return new MotionKeyPosition().mo24617h(this);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: h */
    public MotionKey mo24617h(MotionKey motionKey) {
        super.mo24617h(motionKey);
        MotionKeyPosition motionKeyPosition = (MotionKeyPosition) motionKey;
        this.f32347h = motionKeyPosition.f32347h;
        this.f32348i = motionKeyPosition.f32348i;
        this.f32349j = motionKeyPosition.f32349j;
        this.f32350k = motionKeyPosition.f32350k;
        this.f32351l = Float.NaN;
        this.f32352m = motionKeyPosition.f32352m;
        this.f32353n = motionKeyPosition.f32353n;
        this.f32354o = motionKeyPosition.f32354o;
        this.f32355p = motionKeyPosition.f32355p;
        this.f32357r = motionKeyPosition.f32357r;
        this.f32358s = motionKeyPosition.f32358s;
        return this;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: i */
    public void mo24618i(HashSet hashSet) {
    }
}
