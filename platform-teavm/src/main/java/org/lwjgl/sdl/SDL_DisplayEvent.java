package org.lwjgl.sdl;

/** Eagler 26.4 browser emulation of LWJGL SDL3 (generated signatures; see SDLWeb for behaviour). */
public class SDL_DisplayEvent {
	private final java.util.HashMap<String, Object> __f = new java.util.HashMap<>();
	public int type() { Object v = this.__f.get("type"); return v == null ? 0 : (Integer) v; }
	public int displayID() { Object v = this.__f.get("displayID"); return v == null ? 0 : (Integer) v; }
	public int data1() { Object v = this.__f.get("data1"); return v == null ? 0 : (Integer) v; }
	public int data2() { Object v = this.__f.get("data2"); return v == null ? 0 : (Integer) v; }
	public SDL_DisplayEvent type(int p0) { this.__f.put("type", p0); return this; }
	public SDL_DisplayEvent displayID(int p0) { this.__f.put("displayID", p0); return this; }
	public SDL_DisplayEvent data1(int p0) { this.__f.put("data1", p0); return this; }
	public SDL_DisplayEvent data2(int p0) { this.__f.put("data2", p0); return this; }
	public SDL_DisplayEvent set(int p0, long p1, int p2, int p3, int p4) { return this; }
	public SDL_DisplayEvent set(SDL_DisplayEvent p0) { this.__f.put("set", p0); return this; }
	public static SDL_DisplayEvent malloc() { return new SDL_DisplayEvent(); }
	public static SDL_DisplayEvent calloc() { return new SDL_DisplayEvent(); }
	public static SDL_DisplayEvent create() { return new SDL_DisplayEvent(); }
	public static SDL_DisplayEvent create(long p0) { return new SDL_DisplayEvent(); }
	public static SDL_DisplayEvent.Buffer malloc(int p0) { return new SDL_DisplayEvent.Buffer(); }
	public static SDL_DisplayEvent.Buffer calloc(int p0) { return new SDL_DisplayEvent.Buffer(); }
	public static SDL_DisplayEvent.Buffer create(int p0) { return new SDL_DisplayEvent.Buffer(); }
	public static SDL_DisplayEvent.Buffer create(long p0, int p1) { return new SDL_DisplayEvent.Buffer(); }
	public static SDL_DisplayEvent malloc(org.lwjgl.system.MemoryStack p0) { return new SDL_DisplayEvent(); }
	public static SDL_DisplayEvent calloc(org.lwjgl.system.MemoryStack p0) { return new SDL_DisplayEvent(); }
	public static SDL_DisplayEvent.Buffer malloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_DisplayEvent.Buffer(); }
	public static SDL_DisplayEvent.Buffer calloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_DisplayEvent.Buffer(); }
	public void free() {}
	public void close() {}
	public long address() { return 0L; }
	public static class Buffer implements java.lang.Iterable<SDL_DisplayEvent> {
		private final java.util.ArrayList<SDL_DisplayEvent> items = new java.util.ArrayList<>();
		public Buffer() {}
		public SDL_DisplayEvent get(int i) { while (items.size() <= i) items.add(new SDL_DisplayEvent()); return items.get(i); }
		public int remaining() { return items.size(); }
		public int limit() { return items.size(); }
		public int capacity() { return items.size(); }
		public java.util.Iterator<SDL_DisplayEvent> iterator() { return items.iterator(); }
		public void free() {}
		public void close() {}
		public int type() { return 0; }
		public int displayID() { return 0; }
		public int data1() { return 0; }
		public int data2() { return 0; }
		public SDL_DisplayEvent.Buffer type(int p0) { return this; }
		public SDL_DisplayEvent.Buffer displayID(int p0) { return this; }
		public SDL_DisplayEvent.Buffer data1(int p0) { return this; }
		public SDL_DisplayEvent.Buffer data2(int p0) { return this; }
	}
}
