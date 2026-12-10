package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.widget.R;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class KeyPosition extends KeyPositionBase {

    /* JADX INFO: renamed from: h */
    String f33443h = null;

    /* JADX INFO: renamed from: i */
    int f33444i = Key.f33396f;

    /* JADX INFO: renamed from: j */
    int f33445j = 0;

    /* JADX INFO: renamed from: k */
    float f33446k = Float.NaN;

    /* JADX INFO: renamed from: l */
    float f33447l = Float.NaN;

    /* JADX INFO: renamed from: m */
    float f33448m = Float.NaN;

    /* JADX INFO: renamed from: n */
    float f33449n = Float.NaN;

    /* JADX INFO: renamed from: o */
    float f33450o = Float.NaN;

    /* JADX INFO: renamed from: p */
    float f33451p = Float.NaN;

    /* JADX INFO: renamed from: q */
    int f33452q = 0;

    /* JADX INFO: renamed from: r */
    private float f33453r = Float.NaN;

    /* JADX INFO: renamed from: s */
    private float f33454s = Float.NaN;

    /* JADX INFO: loaded from: classes9.dex */
    private static class Loader {

        /* JADX INFO: renamed from: a */
        private static SparseIntArray f33455a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f33455a = sparseIntArray;
            sparseIntArray.append(R.styleable.f34755r6, 1);
            f33455a.append(R.styleable.f34731p6, 2);
            f33455a.append(R.styleable.f34839y6, 3);
            f33455a.append(R.styleable.f34707n6, 4);
            f33455a.append(R.styleable.f34719o6, 5);
            f33455a.append(R.styleable.f34803v6, 6);
            f33455a.append(R.styleable.f34815w6, 7);
            f33455a.append(R.styleable.f34743q6, 9);
            f33455a.append(R.styleable.f34827x6, 8);
            f33455a.append(R.styleable.f34791u6, 11);
            f33455a.append(R.styleable.f34779t6, 12);
            f33455a.append(R.styleable.f34767s6, 10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static void m25700b(KeyPosition keyPosition, TypedArray typedArray) {
            int indexCount = typedArray.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArray.getIndex(i3);
                switch (f33455a.get(index)) {
                    case 1:
                        if (MotionLayout.f33571E0) {
                            int resourceId = typedArray.getResourceId(index, keyPosition.f33398b);
                            keyPosition.f33398b = resourceId;
                            if (resourceId == -1) {
                                keyPosition.f33399c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            keyPosition.f33399c = typedArray.getString(index);
                        } else {
                            keyPosition.f33398b = typedArray.getResourceId(index, keyPosition.f33398b);
                        }
                        break;
                    case 2:
                        keyPosition.f33397a = typedArray.getInt(index, keyPosition.f33397a);
                        break;
                    case 3:
                        if (typedArray.peekValue(index).type == 3) {
                            keyPosition.f33443h = typedArray.getString(index);
                        } else {
                            keyPosition.f33443h = Easing.f32421c[typedArray.getInteger(index, 0)];
                        }
                        break;
                    case 4:
                        keyPosition.f33456g = typedArray.getInteger(index, keyPosition.f33456g);
                        break;
                    case 5:
                        keyPosition.f33445j = typedArray.getInt(index, keyPosition.f33445j);
                        break;
                    case 6:
                        keyPosition.f33448m = typedArray.getFloat(index, keyPosition.f33448m);
                        break;
                    case 7:
                        keyPosition.f33449n = typedArray.getFloat(index, keyPosition.f33449n);
                        break;
                    case 8:
                        float f3 = typedArray.getFloat(index, keyPosition.f33447l);
                        keyPosition.f33446k = f3;
                        keyPosition.f33447l = f3;
                        break;
                    case 9:
                        keyPosition.f33452q = typedArray.getInt(index, keyPosition.f33452q);
                        break;
                    case 10:
                        keyPosition.f33444i = typedArray.getInt(index, keyPosition.f33444i);
                        break;
                    case 11:
                        keyPosition.f33446k = typedArray.getFloat(index, keyPosition.f33446k);
                        break;
                    case 12:
                        keyPosition.f33447l = typedArray.getFloat(index, keyPosition.f33447l);
                        break;
                    default:
                        Log.e("KeyPosition", "unused attribute 0x" + Integer.toHexString(index) + "   " + f33455a.get(index));
                        break;
                }
            }
            if (keyPosition.f33397a == -1) {
                Log.e("KeyPosition", "no frame position");
            }
        }
    }

    public KeyPosition() {
        this.f33400d = 2;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: a */
    public void mo25606a(HashMap map) {
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: b */
    public Key clone() {
        return new KeyPosition().mo25608c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: c */
    public Key mo25608c(Key key) {
        super.mo25608c(key);
        KeyPosition keyPosition = (KeyPosition) key;
        this.f33443h = keyPosition.f33443h;
        this.f33444i = keyPosition.f33444i;
        this.f33445j = keyPosition.f33445j;
        this.f33446k = keyPosition.f33446k;
        this.f33447l = Float.NaN;
        this.f33448m = keyPosition.f33448m;
        this.f33449n = keyPosition.f33449n;
        this.f33450o = keyPosition.f33450o;
        this.f33451p = keyPosition.f33451p;
        this.f33453r = keyPosition.f33453r;
        this.f33454s = keyPosition.f33454s;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: e */
    public void mo25610e(Context context, AttributeSet attributeSet) {
        Loader.m25700b(this, context.obtainStyledAttributes(attributeSet, R.styleable.f34695m6));
    }

    /* JADX INFO: renamed from: m */
    public void m25697m(int i3) {
        this.f33452q = i3;
    }

    /* JADX INFO: renamed from: n */
    public void m25698n(String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "transitionEasing":
                this.f33443h = obj.toString();
                break;
            case "percentWidth":
                this.f33446k = m25616k(obj);
                break;
            case "percentHeight":
                this.f33447l = m25616k(obj);
                break;
            case "drawPath":
                this.f33445j = m25617l(obj);
                break;
            case "sizePercent":
                float fM25616k = m25616k(obj);
                this.f33446k = fM25616k;
                this.f33447l = fM25616k;
                break;
            case "percentX":
                this.f33448m = m25616k(obj);
                break;
            case "percentY":
                this.f33449n = m25616k(obj);
                break;
        }
    }
}
