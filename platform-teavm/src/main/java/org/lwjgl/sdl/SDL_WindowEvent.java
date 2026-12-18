package org.lwjgl.sdl;

/** Eagler 26.4 browser emulation of LWJGL SDL3 (generated signatures; see SDLWeb for behaviour). */
public class SDL_WindowEvent {
	private final java.util.HashMap<String, Object> __f = new java.util.HashMap<>();
	public int type() { Object v = this.__f.get("type"); return v == null ? 0 : (Integer) v; }
	public int data1() { Object v = this.__f.get("data1"); return v == null ? 0 : (Integer) v; }
	public int data2() { Object v = this.__f.get("data2"); return v == null ? 0 : (Integer) v; }
	public SDL_WindowEvent type(int p0) { this.__f.put("type", p0); return this; }
	public SDL_WindowEvent data1(int p0) { this.__f.put("data1", p0); return this; }
	public SDL_WindowEvent data2(int p0) { this.__f.put("data2", p0); return this; }
	public SDL_WindowEvent set(int p0, long p1, int p2, int p3, int p4) { return this; }
	public SDL_WindowEvent set(SDL_WindowEvent p0) { this.__f.put("set", p0); return this; }
	public static SDL_WindowEvent malloc() { return new SDL_WindowEvent(); }
	public static SDL_WindowEvent calloc() { return new SDL_WindowEvent(); }
	public static SDL_WindowEvent create() { return new SDL_WindowEvent(); }
	public static SDL_WindowEvent create(long p0) { return new SDL_WindowEvent(); }
	public static SDL_WindowEvent.Buffer malloc(int p0) { return new SDL_WindowEvent.Buffer(); }
	public static SDL_WindowEvent.Buffer calloc(int p0) { return new SDL_WindowEvent.Buffer(); }
	public static SDL_WindowEvent.Buffer create(int p0) { return new SDL_WindowEvent.Buffer(); }
	public static SDL_WindowEvent.Buffer create(long p0, int p1) { return new SDL_WindowEvent.Buffer(); }
	public static SDL_WindowEvent malloc(org.lwjgl.system.MemoryStack p0) { return new SDL_WindowEvent(); }
	public static SDL_WindowEvent calloc(org.lwjgl.system.MemoryStack p0) { return new SDL_WindowEvent(); }
	public static SDL_WindowEvent.Buffer malloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_WindowEvent.Buffer(); }
	public static SDL_WindowEvent.Buffer calloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_WindowEvent.Buffer(); }
	public void free() {}
	public void close() {}
	public long address() { return 0L; }
	public static class Buffer implements java.lang.Iterable<SDL_WindowEvent> {
		private final java.util.ArrayList<SDL_WindowEvent> items = new java.util.ArrayList<>();
		public Buffer() {}
		public SDL_WindowEvent get(int i) { while (items.size() <= i) items.add(new SDL_WindowEvent()); return items.get(i); }
		public int remaining() { return items.size(); }
		public int limit() { return items.size(); }
		public int capacity() { return items.size(); }
		public java.util.Iterator<SDL_WindowEvent> iterator() { return items.iterator(); }
		public void free() {}
		public void close() {}
		public int type() { return 0; }
		public int data1() { return 0; }
		public int data2() { return 0; }
		public SDL_WindowEvent.Buffer type(int p0) { return this; }
		public SDL_WindowEvent.Buffer data1(int p0) { return this; }
		public SDL_WindowEvent.Buffer data2(int p0) { return this; }
	}
}
