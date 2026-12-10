package dagger.hilt.android.flags;

import android.content.Context;
import dagger.Module;
import dagger.hilt.EntryPoint;
import dagger.hilt.InstallIn;
import dagger.hilt.android.EntryPointAccessors;
import dagger.hilt.internal.Preconditions;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.util.Set;
import javax.inject.Qualifier;

/* JADX INFO: loaded from: classes.dex */
public final class FragmentGetContextFix {

    @Target({ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD})
    @Qualifier
    public @interface DisableFragmentGetContextFix {
    }

    @EntryPoint
    @InstallIn
    public interface FragmentGetContextFixEntryPoint {
        /* JADX INFO: renamed from: f */
        Set mo99890f();
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Module
    @InstallIn
    static abstract class FragmentGetContextFixModule {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m143730a(Context context) {
        Set setMo99890f = ((FragmentGetContextFixEntryPoint) EntryPointAccessors.m143729a(context, FragmentGetContextFixEntryPoint.class)).mo99890f();
        Preconditions.m143788c(setMo99890f.size() <= 1, "Cannot bind the flag @DisableFragmentGetContextFix more than once.", new Object[0]);
        if (setMo99890f.isEmpty()) {
            return true;
        }
        return ((Boolean) setMo99890f.iterator().next()).booleanValue();
    }
}
