package com.unity3d.services.ads.adunit;

/* JADX INFO: loaded from: classes14.dex */
public class AdUnitMotionEvent {
    private int _action;
    private int _deviceId;
    private long _eventTime;
    private boolean _isObscured;
    private float _pressure;
    private float _size;
    private int _source;
    private int _toolType;

    /* JADX INFO: renamed from: _x */
    private float f131494_x;

    /* JADX INFO: renamed from: _y */
    private float f131495_y;

    public AdUnitMotionEvent(int i3, boolean z2, int i4, int i5, int i6, float f3, float f4, long j3, float f5, float f6) {
        this._action = i3;
        this._isObscured = z2;
        this._toolType = i4;
        this._source = i5;
        this._deviceId = i6;
        this.f131494_x = f3;
        this.f131495_y = f4;
        this._eventTime = j3;
        this._pressure = f5;
        this._size = f6;
    }

    public int getAction() {
        return this._action;
    }

    public int getDeviceId() {
        return this._deviceId;
    }

    public long getEventTime() {
        return this._eventTime;
    }

    public float getPressure() {
        return this._pressure;
    }

    public float getSize() {
        return this._size;
    }

    public int getSource() {
        return this._source;
    }

    public int getToolType() {
        return this._toolType;
    }

    public float getX() {
        return this.f131494_x;
    }

    public float getY() {
        return this.f131495_y;
    }

    public boolean isObscured() {
        return this._isObscured;
    }
}
