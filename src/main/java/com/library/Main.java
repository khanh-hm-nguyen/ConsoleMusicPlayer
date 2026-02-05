package com.library;

import com.library.model.Song;
import com.library.service.PlaylistService;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Scanner input = new Scanner(System.in);
        PlaylistService service = new PlaylistService();

        service.initData();

        List<Song> playList = service.getPlaylist();
        ListIterator<Song> iterator = playList.listIterator();

        boolean isRunning = true;
        boolean isForward = true;

        if (playList.isEmpty()) {
            System.out.println("Playlist is empty");
            return;
        }

        System.out.println("Now Playing: " + iterator.next());
        isForward = true;

        while (isRunning) {
            System.out.println("""
                    --- The Menu ---
                    1. Play Next Song
                    2. Play Previous Song
                    3. Replay Current Song
                    4. List All Songs
                    5. Delete Current Song
                    6. Exit
                    Enter your choice:""");

            int option = input.nextInt();
            input.nextLine();

            switch (option) {
                case 1 : {
                    System.out.println("1. Play Next Song\n");

                    if (!isForward) {
                        if (iterator.hasNext()) {
                            iterator.next();
                        }
                        isForward = true;
                    }

                    if (iterator.hasNext()) {
                        System.out.println("Now Playing: " + iterator.next());
                    } else {
                        System.out.println("You have reached the end of the playlist!");
                    }

                    break;
                }
                case 2 : {
                    System.out.println("2. Play Previous Song\n");

                    if (isForward) {
                        if (iterator.hasPrevious()) {
                            iterator.previous();
                        }
                        isForward = false;
                    }

                    if (iterator.hasPrevious()) {
                        System.out.println("Now Playing: " + iterator.previous());
                    } else {
                        System.out.println("You have reached the top of the playlist!");
                    }

                    break;
                }
                case 3 : {
                    System.out.println("3. Replay Current Song\n");

                    if (!isForward) {
                        if (iterator.hasNext()) {
                            System.out.println("Now Playing: " + iterator.next());
                            iterator.next(); // restore position
                        }
                        isForward = true;
                    } else {
                        if (iterator.hasPrevious()) {
                            System.out.println("Now Playing: " + iterator.previous());
                            iterator.previous(); // restore postion
                        }
                        isForward = false;
                    }

                    break;
                }
                case 4 : {
                    System.out.println("4. List All Songs\n");
                    for (Song song : service.getPlaylist()) {
                        System.out.println(song);
                    }

                    break;
                }
                case 5 : {
                    if (!playList.isEmpty()) {
                        iterator.remove();
                        System.out.println("Song deleted.");

                        if (iterator.hasNext()) {
                            System.out.println("Now playing: " + iterator.next());
                            isForward = true;
                        } else if (iterator.hasPrevious()) {
                            System.out.println("Now playing: " + iterator.previous());
                            isForward = false;
                        }
                    } else {
                        System.out.println("Playlist is already empty.");
                    }
                    break;
                }
                case 6 : {
                    System.out.println("6. Exit\n");
                    isRunning = false;
                    break;
                }
                default :{
                    System.out.println("Please enter valid option");
                }
            }
        }
    }
}
