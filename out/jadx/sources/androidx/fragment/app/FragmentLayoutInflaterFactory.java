package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.R;
import androidx.fragment.app.strictmode.FragmentStrictMode;

/* JADX INFO: loaded from: classes2.dex */
class FragmentLayoutInflaterFactory implements LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: b */
    final FragmentManager f37710b;

    FragmentLayoutInflaterFactory(FragmentManager fragmentManager) {
        this.f37710b = fragmentManager;
    }

    @Override // android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        final FragmentStateManager fragmentStateManagerM31039z;
        if (FragmentContainerView.class.getName().equals(str)) {
            return new FragmentContainerView(context, attributeSet, this.f37710b);
        }
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.f37599a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(R.styleable.f37600b);
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.f37601c, -1);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.f37602d);
        typedArrayObtainStyledAttributes.recycle();
        if (attributeValue == null || !FragmentFactory.isFragmentClass(context.getClassLoader(), attributeValue)) {
            return null;
        }
        int id = view != null ? view.getId() : 0;
        if (id == -1 && resourceId == -1 && string == null) {
            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
        }
        Fragment fragmentM31013l0 = resourceId != -1 ? this.f37710b.m31013l0(resourceId) : null;
        if (fragmentM31013l0 == null && string != null) {
            fragmentM31013l0 = this.f37710b.m31016m0(string);
        }
        if (fragmentM31013l0 == null && id != -1) {
            fragmentM31013l0 = this.f37710b.m31013l0(id);
        }
        if (fragmentM31013l0 == null) {
            fragmentM31013l0 = this.f37710b.m31040z0().instantiate(context.getClassLoader(), attributeValue);
            fragmentM31013l0.mFromLayout = true;
            fragmentM31013l0.mFragmentId = resourceId != 0 ? resourceId : id;
            fragmentM31013l0.mContainerId = id;
            fragmentM31013l0.mTag = string;
            fragmentM31013l0.mInLayout = true;
            FragmentManager fragmentManager = this.f37710b;
            fragmentM31013l0.mFragmentManager = fragmentManager;
            fragmentM31013l0.mHost = fragmentManager.m30946C0();
            fragmentM31013l0.onInflate(this.f37710b.m30946C0().m30869f(), attributeSet, fragmentM31013l0.mSavedFragmentState);
            fragmentStateManagerM31039z = this.f37710b.m31007j(fragmentM31013l0);
            if (FragmentManager.m30899P0(2)) {
                Log.v("FragmentManager", "Fragment " + fragmentM31013l0 + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        } else {
            if (fragmentM31013l0.mInLayout) {
                throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
            }
            fragmentM31013l0.mInLayout = true;
            FragmentManager fragmentManager2 = this.f37710b;
            fragmentM31013l0.mFragmentManager = fragmentManager2;
            fragmentM31013l0.mHost = fragmentManager2.m30946C0();
            fragmentM31013l0.onInflate(this.f37710b.m30946C0().m30869f(), attributeSet, fragmentM31013l0.mSavedFragmentState);
            fragmentStateManagerM31039z = this.f37710b.m31039z(fragmentM31013l0);
            if (FragmentManager.m30899P0(2)) {
                Log.v("FragmentManager", "Retained Fragment " + fragmentM31013l0 + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
            }
        }
        ViewGroup viewGroup = (ViewGroup) view;
        FragmentStrictMode.m31241i(fragmentM31013l0, viewGroup);
        fragmentM31013l0.mContainer = viewGroup;
        fragmentStateManagerM31039z.m31089m();
        fragmentStateManagerM31039z.m31087j();
        View view2 = fragmentM31013l0.mView;
        if (view2 == null) {
            throw new IllegalStateException("Fragment " + attributeValue + " did not create a view.");
        }
        if (resourceId != 0) {
            view2.setId(resourceId);
        }
        if (fragmentM31013l0.mView.getTag() == null) {
            fragmentM31013l0.mView.setTag(string);
        }
        fragmentM31013l0.mView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.fragment.app.FragmentLayoutInflaterFactory.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view3) {
                Fragment fragmentM31088k = fragmentStateManagerM31039z.m31088k();
                fragmentStateManagerM31039z.m31089m();
                SpecialEffectsController.m31197r((ViewGroup) fragmentM31088k.mView.getParent(), FragmentLayoutInflaterFactory.this.f37710b).m31205n();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view3) {
            }
        });
        return fragmentM31013l0.mView;
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
