package com.mbridge.msdk.newreward.function.common;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.p255b.C16401e;
import com.mbridge.msdk.foundation.same.p255b.EnumC16399c;
import com.mbridge.msdk.foundation.tools.FastKV;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes12.dex */
public final class MBridgeSharedPreferenceModel {
    private static final String DEFAULT_NAME = "mbridge_new_config";
    private volatile FastKV mFastKV;
    private final String mName;
    private static final ConcurrentHashMap<String, String> mStringCache = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Integer> mIntegerCache = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Long> mLongCache = new ConcurrentHashMap<>();
    private static final Map<String, MBridgeSharedPreferenceModel> mInstanceMap = new HashMap();
    private static final String mPath = C16401e.m112503a(EnumC16399c.MBRIDGE_700_CONFIG) + File.separator;

    private MBridgeSharedPreferenceModel(String str) {
        this.mName = str;
        initFastKV();
    }

    public static MBridgeSharedPreferenceModel getInstance() {
        return getInstance("");
    }

    public static MBridgeSharedPreferenceModel getInstance(String str) {
        MBridgeSharedPreferenceModel mBridgeSharedPreferenceModel;
        Map<String, MBridgeSharedPreferenceModel> map = mInstanceMap;
        synchronized (map) {
            try {
                if (TextUtils.isEmpty(str)) {
                    str = DEFAULT_NAME;
                }
                mBridgeSharedPreferenceModel = map.get(str);
                if (mBridgeSharedPreferenceModel == null) {
                    mBridgeSharedPreferenceModel = new MBridgeSharedPreferenceModel(str);
                    map.put(str, mBridgeSharedPreferenceModel);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return mBridgeSharedPreferenceModel;
    }

    private int getIntegerValue(String str, int i3) {
        if (this.mFastKV == null) {
            initFastKV();
        }
        try {
            int i4 = this.mFastKV.getInt(str, i3);
            mIntegerCache.put(str, Integer.valueOf(i4));
            return i4;
        } catch (Exception unused) {
            return i3;
        }
    }

    private long getLongValue(String str, long j3) {
        if (this.mFastKV == null) {
            initFastKV();
        }
        try {
            long j4 = this.mFastKV.getLong(str, j3);
            mLongCache.put(str, Long.valueOf(j4));
            return j4;
        } catch (Exception unused) {
            return j3;
        }
    }

    private String getStringValue(String str, String str2) {
        if (this.mFastKV == null) {
            initFastKV();
        }
        String string = this.mFastKV.getString(str, str2);
        if (string != null) {
            mStringCache.put(str, string);
        }
        return string;
    }

    private void initFastKV() {
        if (this.mFastKV == null) {
            try {
                this.mFastKV = new FastKV.Builder(mPath, this.mName).build();
            } catch (Exception unused) {
            }
        }
    }

    private void putIntegerValue(String str, int i3) {
        try {
            mIntegerCache.put(str, Integer.valueOf(i3));
        } catch (Exception unused) {
        }
        try {
            this.mFastKV.putInt(str, i3);
        } catch (Exception unused2) {
        }
    }

    private void putLongValue(String str, long j3) {
        try {
            mLongCache.put(str, Long.valueOf(j3));
        } catch (Exception unused) {
        }
        try {
            this.mFastKV.putLong(str, j3);
        } catch (Exception unused2) {
        }
    }

    private void putStringValue(String str, String str2) {
        try {
            mStringCache.put(str, str2);
            this.mFastKV.putString(str, str2);
        } catch (Exception unused) {
        }
    }

    public final void clear() {
        mStringCache.clear();
        mIntegerCache.clear();
        mLongCache.clear();
        if (this.mFastKV != null) {
            this.mFastKV.clear();
        }
    }

    public final int getInteger(String str, int i3) {
        Integer num;
        if (TextUtils.isEmpty(str)) {
            return i3;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = mIntegerCache;
        return (!concurrentHashMap.containsKey(str) || (num = concurrentHashMap.get(str)) == null) ? getIntegerValue(str, i3) : num.intValue();
    }

    public final long getLong(String str, long j3) {
        Long l2;
        if (TextUtils.isEmpty(str)) {
            return j3;
        }
        ConcurrentHashMap<String, Long> concurrentHashMap = mLongCache;
        return (!concurrentHashMap.containsKey(str) || (l2 = concurrentHashMap.get(str)) == null) ? getLongValue(str, j3) : l2.longValue();
    }

    public final String getString(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        ConcurrentHashMap<String, String> concurrentHashMap = mStringCache;
        return concurrentHashMap.containsKey(str) ? concurrentHashMap.get(str) : getStringValue(str, str2);
    }

    public final void init() {
    }

    public final void putInteger(String str, int i3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap = mIntegerCache;
        if (!concurrentHashMap.containsKey(str)) {
            putIntegerValue(str, i3);
            return;
        }
        Integer num = concurrentHashMap.get(str);
        if (num == null || num.intValue() != i3) {
            putIntegerValue(str, i3);
        }
    }

    public final void putLong(String str, long j3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ConcurrentHashMap<String, Long> concurrentHashMap = mLongCache;
        if (!concurrentHashMap.containsKey(str)) {
            putLongValue(str, j3);
            return;
        }
        Long l2 = concurrentHashMap.get(str);
        if (l2 == null || l2.longValue() != j3) {
            putLongValue(str, j3);
        }
    }

    public final void putString(String str, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        ConcurrentHashMap<String, String> concurrentHashMap = mStringCache;
        if (!concurrentHashMap.containsKey(str)) {
            putStringValue(str, str2);
        } else {
            if (TextUtils.equals(concurrentHashMap.get(str), str2)) {
                return;
            }
            putStringValue(str, str2);
        }
    }
}
