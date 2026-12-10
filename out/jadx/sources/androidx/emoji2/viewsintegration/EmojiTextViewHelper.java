package androidx.emoji2.viewsintegration;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiCompat;

/* JADX INFO: loaded from: classes5.dex */
public final class EmojiTextViewHelper {

    /* JADX INFO: renamed from: a */
    private final HelperInternal f37485a;

    /* JADX INFO: loaded from: classes3.dex */
    static class HelperInternal {
        HelperInternal() {
        }

        /* JADX INFO: renamed from: a */
        InputFilter[] mo30661a(InputFilter[] inputFilterArr) {
            return inputFilterArr;
        }

        /* JADX INFO: renamed from: b */
        public boolean mo30662b() {
            return false;
        }

        /* JADX INFO: renamed from: c */
        void mo30663c(boolean z2) {
        }

        /* JADX INFO: renamed from: d */
        void mo30664d(boolean z2) {
        }

        /* JADX INFO: renamed from: e */
        TransformationMethod mo30665e(TransformationMethod transformationMethod) {
            return transformationMethod;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    private static class HelperInternal19 extends HelperInternal {

        /* JADX INFO: renamed from: a */
        private final TextView f37486a;

        /* JADX INFO: renamed from: b */
        private final EmojiInputFilter f37487b;

        /* JADX INFO: renamed from: c */
        private boolean f37488c = true;

        HelperInternal19(TextView textView) {
            this.f37486a = textView;
            this.f37487b = new EmojiInputFilter(textView);
        }

        /* JADX INFO: renamed from: f */
        private InputFilter[] m30666f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f37487b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f37487b;
            return inputFilterArr2;
        }

        /* JADX INFO: renamed from: g */
        private SparseArray m30667g(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i3 = 0; i3 < inputFilterArr.length; i3++) {
                InputFilter inputFilter = inputFilterArr[i3];
                if (inputFilter instanceof EmojiInputFilter) {
                    sparseArray.put(i3, inputFilter);
                }
            }
            return sparseArray;
        }

        /* JADX INFO: renamed from: h */
        private InputFilter[] m30668h(InputFilter[] inputFilterArr) {
            SparseArray sparseArrayM30667g = m30667g(inputFilterArr);
            if (sparseArrayM30667g.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayM30667g.size()];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                if (sparseArrayM30667g.indexOfKey(i4) < 0) {
                    inputFilterArr2[i3] = inputFilterArr[i4];
                    i3++;
                }
            }
            return inputFilterArr2;
        }

        /* JADX INFO: renamed from: j */
        private TransformationMethod m30669j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof EmojiTransformationMethod ? ((EmojiTransformationMethod) transformationMethod).m30679a() : transformationMethod;
        }

        /* JADX INFO: renamed from: k */
        private void m30670k() {
            this.f37486a.setFilters(mo30661a(this.f37486a.getFilters()));
        }

        /* JADX INFO: renamed from: m */
        private TransformationMethod m30671m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof EmojiTransformationMethod) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new EmojiTransformationMethod(transformationMethod);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        /* JADX INFO: renamed from: a */
        InputFilter[] mo30661a(InputFilter[] inputFilterArr) {
            return !this.f37488c ? m30668h(inputFilterArr) : m30666f(inputFilterArr);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        /* JADX INFO: renamed from: b */
        public boolean mo30662b() {
            return this.f37488c;
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        /* JADX INFO: renamed from: c */
        void mo30663c(boolean z2) {
            if (z2) {
                m30673l();
            }
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        /* JADX INFO: renamed from: d */
        void mo30664d(boolean z2) {
            this.f37488c = z2;
            m30673l();
            m30670k();
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        /* JADX INFO: renamed from: e */
        TransformationMethod mo30665e(TransformationMethod transformationMethod) {
            return this.f37488c ? m30671m(transformationMethod) : m30669j(transformationMethod);
        }

        /* JADX INFO: renamed from: i */
        void m30672i(boolean z2) {
            this.f37488c = z2;
        }

        /* JADX INFO: renamed from: l */
        void m30673l() {
            this.f37486a.setTransformationMethod(mo30665e(this.f37486a.getTransformationMethod()));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    private static class SkippingHelper19 extends HelperInternal {

        /* JADX INFO: renamed from: a */
        private final HelperInternal19 f37489a;

        SkippingHelper19(TextView textView) {
            this.f37489a = new HelperInternal19(textView);
        }

        /* JADX INFO: renamed from: f */
        private boolean m30674f() {
            return !EmojiCompat.m30420k();
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        /* JADX INFO: renamed from: a */
        InputFilter[] mo30661a(InputFilter[] inputFilterArr) {
            return m30674f() ? inputFilterArr : this.f37489a.mo30661a(inputFilterArr);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        /* JADX INFO: renamed from: b */
        public boolean mo30662b() {
            return this.f37489a.mo30662b();
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        /* JADX INFO: renamed from: c */
        void mo30663c(boolean z2) {
            if (m30674f()) {
                return;
            }
            this.f37489a.mo30663c(z2);
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        /* JADX INFO: renamed from: d */
        void mo30664d(boolean z2) {
            if (m30674f()) {
                this.f37489a.m30672i(z2);
            } else {
                this.f37489a.mo30664d(z2);
            }
        }

        @Override // androidx.emoji2.viewsintegration.EmojiTextViewHelper.HelperInternal
        /* JADX INFO: renamed from: e */
        TransformationMethod mo30665e(TransformationMethod transformationMethod) {
            return m30674f() ? transformationMethod : this.f37489a.mo30665e(transformationMethod);
        }
    }

    public EmojiTextViewHelper(TextView textView, boolean z2) {
        Preconditions.m27671i(textView, "textView cannot be null");
        if (z2) {
            this.f37485a = new HelperInternal19(textView);
        } else {
            this.f37485a = new SkippingHelper19(textView);
        }
    }

    /* JADX INFO: renamed from: a */
    public InputFilter[] m30656a(InputFilter[] inputFilterArr) {
        return this.f37485a.mo30661a(inputFilterArr);
    }

    /* JADX INFO: renamed from: b */
    public boolean m30657b() {
        return this.f37485a.mo30662b();
    }

    /* JADX INFO: renamed from: c */
    public void m30658c(boolean z2) {
        this.f37485a.mo30663c(z2);
    }

    /* JADX INFO: renamed from: d */
    public void m30659d(boolean z2) {
        this.f37485a.mo30664d(z2);
    }

    /* JADX INFO: renamed from: e */
    public TransformationMethod m30660e(TransformationMethod transformationMethod) {
        return this.f37485a.mo30665e(transformationMethod);
    }
}
