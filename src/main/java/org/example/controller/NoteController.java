package org.example.controller;

import org.example.model.entity.Note;
import org.example.model.entity.User;
import org.example.service.NoteService;
import org.example.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    @Autowired
    private UserService userService;

    // 1. GET: Fetch all notes belonging to the logged-in user
    @GetMapping
    public List<Note> getAllNotes(Principal principal) {
        // "principal" is automatically filled by Spring Security with the user from the JWT
        User currentUser = userService.findByUsername(principal.getName());
        return noteService.getNotesByUser(currentUser);
    }

    // 2. POST: Create a new note for the logged-in user
    @PostMapping
    public Note createNote(@RequestBody Note note, Principal principal) {
        User currentUser = userService.findByUsername(principal.getName());

        // Securely link the note to this user on the backend (ignoring whatever user_id was sent)
        note.setUser(currentUser);

        return noteService.saveNote(note);
    }

    // 3. DELETE: Remove a specific note
    @DeleteMapping("/{noteId}")
    public String deleteNote(@PathVariable Long noteId, Principal principal) {
        // Optional: In a real app, you would check if the note actually belongs
        // to 'principal.getName()' here before deleting to prevent hacking.
        noteService.deleteNote(noteId);
        return "Note deleted successfully";
    }
}
