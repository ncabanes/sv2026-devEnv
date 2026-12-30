/*
Challenge 05: Plugging in the Christmas Lights

The neighbors across the street have really gone all out with their Christmas 
decorations this year, covering the entire facade of their house in lights. 
Under normal circumstances, I would view this with indifference —or perhaps a 
bit of annoyance— since having flashing lights shining through my window all 
night long is, frankly, quite bothersome.

But this year is different. For various reasons, it has been an especially 
significant year for our family, and rather than relying on the neighbors' 
festive glow, we’ve decided to strike back. The problem is that we only have 
one power outlet on our porch, so we ended up buying a bunch of power 
strips—those devices that plug into an outlet and provide several additional 
sockets for other things. They allow multiple items to be connected to a single 
outlet while also extending the reach of the power source.

By daisy-chaining these power strips together, we can create a large number of 
available sockets, all originating from that single outlet on the porch. 
However, since we have so many lights to put up, we aren't sure if we’ll have 
enough.

Input

Each test case begins with a number, 1 ≤ N ≤ 1,000, representing the number of 
power strips we have purchased. This is followed by N numbers—each between 1 
and 10—indicating the number of sockets on each power strip. Those "strips" 
with only a single socket are essentially extension cords, which are useful for 
bringing electricity to the more distant parts of the facade.

The input ends with a 0, which should not be processed.

Output

For each test case, output the maximum number of sockets that can be made 
available for connecting the lights used to decorate the facade.

Example Input
 
1
5
2
5 5
0

Example Output

5
9
*/

// Solution by Carlos, minor corrections by Nacho

import java.util.Scanner;

public class PluggingInTheChristmasLights {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int strips = sc.nextInt();

        while (strips != 0) {
            int plugs = 0;

            for (int i = 0; i < strips; i++) {
                plugs += sc.nextInt() - 1;
            }
            plugs ++; // Last power strip

            System.out.println(plugs);
            strips = sc.nextInt();
        }
    }
}
