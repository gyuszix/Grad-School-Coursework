Class Descriptions
Interfaces
1.	IShape:
Represents the core behavior of any shape in the photo album. It defines how they behave and what properties they have like positions, dimensions, color etc. It’s a protocol to have uniformity among shapes.
2.	ITransform:
Defines transformations that can be applied to shapes, such as moving, resizing, or changing colors. I purposefully separated them to align my code with low coupling and adhere to segregation of responsibilities. 
3.	ISnapshot:
Represents a snapshot in time of the photo album.
4.	IAlbumModel:
This is the brain of the PhotoAlbum, it defines operations to manage shapes, apply transformations, take snapshots. 
 
Abstract Classes
1.	AbstractShape:
Provides the foundation for all shapes. It specifies how the shapes should be implemented albeit not explicitly, all common behavioral is pushed up here.
2.	AbstractTransform:
Serves as the base for all transformations. It specifies description of transformation and enforces a structure of implementation. 
3.	AbstractSnapshot:
Handles the common features of snapshots, such as generating unique IDs, timestamps, and storing descriptions. It leaves the specifics of how shapes are managed to its concrete implementation.
 
Concrete Classes
1.	RectangleShape:
A concrete implementation of AbstractShape that represents rectangles. It includes specific properties like width and height and provides methods to describe and manage these shapes.
2.	OvalShape:
Represents ovals with x-radius and y-radius. Extends AbstractShape and includes specific methods for handling oval-related properties, like calculating the bounding box.
3.	MoveTransform:
A transformation that changes a shape's position by updating its x and y coordinates. 
4.	ResizeTransform:
A transformation that adjusts a shape's dimensions, such as resizing a rectangle's width and height or changing an oval's radii.
5.	ChangeColorTransform:
A transformation that modifies a shape's color by setting new RGB values. It ensures the color change is applied accurately while respecting color range limits.
6.	Snapshot:
A concrete implementation of AbstractSnapshot that captures the current state of all shapes in the album. It stores a list of shape copies to ensure immutability and allows for easy retrieval and display of snapshot details.
7.	PhotoAlbumModel:
Implements IAlbumModel and acts as the core model of the application. It manages shapes, applies transformations, and captures snapshots, 
8.	ShapeFactory:
A helper class for creating shapes like rectangles or ovals. I included it to have a design patter making future creation of shapes easier and more centralized, less dependent on client usage. This way offers separation of concerns, centralization, and easy of extension in the future.  

Additional Notes:
I included generics selectively in ISnapshot, ITransform and AbstractSnapshot to make sure there is type safety and compile time error handing rather than run time issues. However in classes like PhotoAlbumModel and ShapeFactory I chose not to include them to make my code simpler and more practical. There is a definite tradeoff with flexibility and simplicity.  
I also tried to adhere to SOLID design like making single responsibility classes like ChangeColorTransform. Or the code being open/closed.
There is a focus on reusability and extensibility so I can build upon what I already have for next week’s assignment. 
Inside the test folder I have a aimed to stray from the Happy day testing, I am testing multiple edge cases, and generally offer high coverage. 
