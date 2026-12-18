package org.lwjgl.sdl;

/** Eagler 26.4 browser emulation of LWJGL SDL3 (generated signatures; see SDLWeb for behaviour). */
public class SDL_MessageBoxColorScheme {
	private final java.util.HashMap<String, Object> __f = new java.util.HashMap<>();
	public SDL_MessageBoxColorScheme set(SDL_MessageBoxColorScheme p0) { this.__f.put("set", p0); return this; }
	public static SDL_MessageBoxColorScheme malloc() { return new SDL_MessageBoxColorScheme(); }
	public static SDL_MessageBoxColorScheme calloc() { return new SDL_MessageBoxColorScheme(); }
	public static SDL_MessageBoxColorScheme create() { return new SDL_MessageBoxColorScheme(); }
	public static SDL_MessageBoxColorScheme create(long p0) { return new SDL_MessageBoxColorScheme(); }
	public static SDL_MessageBoxColorScheme.Buffer malloc(int p0) { return new SDL_MessageBoxColorScheme.Buffer(); }
	public static SDL_MessageBoxColorScheme.Buffer calloc(int p0) { return new SDL_MessageBoxColorScheme.Buffer(); }
	public static SDL_MessageBoxColorScheme.Buffer create(int p0) { return new SDL_MessageBoxColorScheme.Buffer(); }
	public static SDL_MessageBoxColorScheme.Buffer create(long p0, int p1) { return new SDL_MessageBoxColorScheme.Buffer(); }
	public static SDL_MessageBoxColorScheme malloc(org.lwjgl.system.MemoryStack p0) { return new SDL_MessageBoxColorScheme(); }
	public static SDL_MessageBoxColorScheme calloc(org.lwjgl.system.MemoryStack p0) { return new SDL_MessageBoxColorScheme(); }
	public static SDL_MessageBoxColorScheme.Buffer malloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_MessageBoxColorScheme.Buffer(); }
	public static SDL_MessageBoxColorScheme.Buffer calloc(int p0, org.lwjgl.system.MemoryStack p1) { return new SDL_MessageBoxColorScheme.Buffer(); }
	public void free() {}
	public void close() {}
	public long address() { return 0L; }
	public static class Buffer implements java.lang.Iterable<SDL_MessageBoxColorScheme> {
		private final java.util.ArrayList<SDL_MessageBoxColorScheme> items = new java.util.ArrayList<>();
		public Buffer() {}
		public SDL_MessageBoxColorScheme get(int i) { while (items.size() <= i) items.add(new SDL_MessageBoxColorScheme()); return items.get(i); }
		public int remaining() { return items.size(); }
		public int limit() { return items.size(); }
		public int capacity() { return items.size(); }
		public java.util.Iterator<SDL_MessageBoxColorScheme> iterator() { return items.iterator(); }
		public void free() {}
		public void close() {}

	}
}
